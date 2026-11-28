
# NILM Machine Learning Module

## Purpose
This module estimates washing-machine ON/OFF status and power consumption from aggregate mains power readings.

## Model Files
- models/washing_machine_classifier.pkl
- models/washing_machine_extra_trees.pkl
- models/washing_machine_features.pkl

## Prediction Code
- src/nilm_predictor.py

## Python Dependencies
- numpy
- pandas
- scikit-learn
- joblib

Install dependencies:

```bash
python3 -m pip install numpy pandas scikit-learn joblib
```

## Import the Prediction Function

```python
import sys
sys.path.insert(0, "ml/src")

from nilm_predictor import predict_washing_machine
```

## Example

```python
readings = [
    540, 542, 545, 543, 548,
    550, 547, 544, 546, 549,
    551, 548, 545, 547, 550,
    552, 549, 546, 548, 551
]

result = predict_washing_machine(readings)
print(result)
```

## Input
At least 20 recent aggregate mains power readings in watts.

## Output
- status: ON or OFF
- estimated_power_watts: estimated appliance power
- on_probability: estimated probability of ON status

## Current Limitations
- Initial prototype; real-time sensor validation is pending.
- Training data and aggregate mains-meter configuration require further verification.
- Predictions should not be treated as confirmed appliance fault diagnoses.

