from fastapi import FastAPI, File, UploadFile, Form, HTTPException
import uvicorn
import random
from pydantic import BaseModel
from typing import Optional

app = FastAPI()

# Data models for the response
class PipelineResults(BaseModel):
    predicted_bandwidth_category: str
    predicted_speed_mbps: float
    selected_compression: str
    compression_percent: float
    compression_ratio: float
    quality_score: float
    quality_status: str
    upload_time_saved_sec: float

class ProcessResponse(BaseModel):
    success: bool
    pipeline_results: PipelineResults
    compressed_image_base64: str = None

# Support both "optimize" and "process_image" endpoints
@app.post("/optimize")
@app.post("/process_image")
async def optimize_image(
    file: Optional[UploadFile] = File(None),
    image: Optional[UploadFile] = File(None), # Some clients use 'image' instead of 'file'
    current_speed_mbps: Optional[str] = Form(None),
    prev_speed_mbps: Optional[str] = Form(None),
    latency_ms: Optional[str] = Form(None),
    fluctuation_percent: Optional[str] = Form(None),
    image_type: Optional[str] = Form(None)
):
    # Determine which file part was sent
    actual_file = file or image
    if not actual_file:
        raise HTTPException(status_code=400, detail="No file uploaded")

    # Use provided speed or random default
    curr_speed = float(current_speed_mbps) if current_speed_mbps else random.uniform(1.0, 10.0)

    # Simulated ML Pipeline Logic
    predicted_speed = curr_speed * random.uniform(0.9, 1.1)

    if predicted_speed < 1.0:
        category, level, strategy = "Critical (Low)", "High", "Neural Autoencoder (Extreme)"
    elif predicted_speed < 5.0:
        category, level, strategy = "Moderate", "Medium", "Wavelet-based Optimization"
    else:
        category, level, strategy = "High", "Low", "Lossless DICOM"

    original_size = 5.2
    comp_percent = 75.0 if level == "High" else (40.0 if level == "Medium" else 10.0)
    ratio = 4.0 if level == "High" else (1.6 if level == "Medium" else 1.1)

    quality_score = round(random.uniform(0.92, 0.99), 4)
    quality_status = "PASSED" if quality_score > 0.9 else "FAIL"

    results = PipelineResults(
        predicted_bandwidth_category=category,
        predicted_speed_mbps=round(predicted_speed, 2),
        selected_compression=strategy,
        compression_percent=comp_percent,
        compression_ratio=ratio,
        quality_score=quality_score,
        quality_status=quality_status,
        upload_time_saved_sec=round(original_size * (comp_percent/100) / (predicted_speed/8), 2)
    )

    # Return structure for OptimizationResponse (the other model) if needed
    # but the current app expects ProcessResponse
    return {
        "success": True,
        "pipeline_results": results,
        "compressed_image_base64": "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mP8z8BQDwAEhQGAhKmMIQAAAABJRU5ErkJggg==",
        # Also include fields for OptimizationResponse just in case
        "original_size": original_size,
        "compressed_size": original_size * (1 - comp_percent/100),
        "compression_ratio": ratio,
        "bandwidth_mbps": round(predicted_speed, 2),
        "predicted_trend": "Stable",
        "processing_time": 1.2
    }

if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=8000)
