import cv2
import os

# ====== Change this to your original image path ======
image_path = "Project/Naruto-Wallpapers-48532.jpg"

# Check if the image file exists
if not os.path.isfile(image_path):
    print(f"Error: Image not found at {image_path}")
    exit()

# Load the image
img = cv2.imread(image_path)

# Verify image loaded successfully
if img is None:
    print("Error: Failed to read the image. Check the file format or path.")
    exit()

# Convert to grayscale
gray = cv2.cvtColor(img, cv2.COLOR_BGR2GRAY)

# Invert the grayscale image
inverted_gray = 255 - gray

# Apply Gaussian blur
blurred = cv2.GaussianBlur(inverted_gray, (21, 21), 0)

# Invert the blurred image
inverted_blur = 255 - blurred

# Create the pencil sketch
sketch = cv2.divide(gray, inverted_blur, scale=256.0)

# Prepare output path in the same folder as original image
folder = os.path.dirname(image_path)
filename, ext = os.path.splitext(os.path.basename(image_path))
output_path = os.path.join(folder, f"{filename}_sketch{ext}")

# Save the sketch
cv2.imwrite(output_path, sketch)

print(f"Sketch successfully saved as {output_path}")
