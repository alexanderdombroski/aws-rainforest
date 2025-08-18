import React, { useState } from "react";
import Button from "@mui/material/Button";
import styled from "@emotion/styled";
import { postData } from "../api/service.ts";

const Input = styled("input")({
  display: "none",
});

// deno-lint-ignore no-unused-vars
const ImageUploader = ({ onUpload }: { onUpload: (url: string) => void }) => {
  const [selectedFile, setSelectedFile] = useState<File | null>(null);

  const handleFileChange = (event: React.ChangeEvent<HTMLInputElement>) => {
    if (event.target.files) {
      setSelectedFile(event.target.files[0]);
    }
  };

  const handleUpload = async () => {
    if (selectedFile) {
      const formData = new FormData();
      formData.append("image", selectedFile);
      try {
        await postData("gallery", formData);
        setSelectedFile(null);
      } catch (error) {
        console.error("Error uploading image:", error);
      }
    }
  };

  return (
    <div>
      <label htmlFor="contained-button-file">
        <Input
          accept="image/*"
          id="contained-button-file"
          type="file"
          onChange={handleFileChange}
        />
        <Button variant="contained" component="span">
          Select Image
        </Button>
      </label>
      <Button
        variant="contained"
        color="primary"
        onClick={handleUpload}
        disabled={!selectedFile}
        style={{ marginLeft: "1rem" }}
      >
        Upload
      </Button>
    </div>
  );
};

export default ImageUploader;
