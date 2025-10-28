import React, { useEffect, useRef } from 'react';

function CloudinaryComp({ onUpload }) {
  const widgetRef = useRef();

  useEffect(() => {
    // Make sure Cloudinary is available
    if (!window.cloudinary) {
      console.error('Cloudinary is not available.');
      return;
    }

    widgetRef.current = window.cloudinary.createUploadWidget(
      {
        cloudName: 'dxious9of',
        uploadPreset: 'f3p3rlja',
      },
      (error, result) => {
        if (!error && result && result.event === 'success') {
          console.log('Upload Success:', result.info);
          if (onUpload) {
            onUpload(result); // send back to parent
          }
        } else if (error) {
          console.error('Upload Error:', error);
        }
      }
    );
  }, [onUpload]);

  const handleUploadClick = () => {
    if (widgetRef.current) {
      widgetRef.current.open();
    } else {
      console.error('Upload widget not initialized.');
    }
  };

  return (
    <div>
      <button type="button" onClick={handleUploadClick}>Upload</button>
    </div>
  );
}

export default CloudinaryComp;