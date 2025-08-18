import { useState, useEffect } from "react";
import styled from "@emotion/styled";
import ImageUploader from "./components/ImageUploader.tsx";
import ImageViewer from "./components/ImageViewer.tsx";
import { Container, Typography, type TypographyProps } from "@mui/material";
import { fetchData } from "./api/service.ts";

const AppContainer = styled(Container)({
  textAlign: "center",
  marginTop: "50px",
  padding: "20px",
  backgroundColor: "#f7f7f7",
  borderRadius: "8px",
  boxShadow: "0 4px 8px rgba(0, 0, 0, 0.1)",
});

const Header = styled(Typography)<TypographyProps>(() => ({
  marginBottom: "30px",
  color: "#333",
}));

function App() {
  const [imageUrls, setImageUrls] = useState<string[]>([]);

  useEffect(() => {
    const loadImages = async () => {
      try {
        const data = await fetchData("gallery/url");
        setImageUrls(data);
      } catch (error) {
        console.error("Error fetching images:", error);
      }
    };
    loadImages();
  }, []);

  const handleUpload = (url: string) => {
    setImageUrls((prevUrls) => [...prevUrls, url]);
  };

  return (
    <AppContainer maxWidth="sm">
      <Header variant="h4" component="h1">
        Image Uploader
      </Header>
      <ImageUploader onUpload={handleUpload} />
      <div style={{ marginTop: "2rem" }}>
        {imageUrls.map((url) => (
          <ImageViewer key={url} imageUrl={url} />
        ))}
      </div>
    </AppContainer>
  );
}

export default App;
