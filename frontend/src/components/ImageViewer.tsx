import Card from "@mui/material/Card";
import CardMedia from "@mui/material/CardMedia";

const ImageViewer = ({ imageUrl }: { imageUrl: string }) => {
  return (
    <Card sx={{ maxWidth: 345, marginTop: 2 }}>
      <CardMedia component="img" height="194" image={imageUrl} alt="Uploaded Image" />
    </Card>
  );
};

export default ImageViewer;
