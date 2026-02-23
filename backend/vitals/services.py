from alerts.models import Alert

def check_vitals_thresholds(vital_sign):
    alerts = []
    patient = vital_sign.patient
    
    # Heart Rate
    if vital_sign.heart_rate < 60:
        alerts.append(("Bradycardia: HR < 60", Alert.Severity.HIGH))
    elif vital_sign.heart_rate > 100:
        alerts.append(("Tachycardia: HR > 100", Alert.Severity.MEDIUM))
        
    # SpO2
    if vital_sign.spo2 < 90:
        alerts.append(("Hypoxia: SpO2 < 90%", Alert.Severity.CRITICAL))
    elif vital_sign.spo2 < 95:
        alerts.append(("Low SpO2: < 95%", Alert.Severity.MEDIUM))

    # BP
    if vital_sign.bp_systolic > 180 or vital_sign.bp_diastolic > 120:
        alerts.append(("Hypertensive Crisis", Alert.Severity.CRITICAL))
    elif vital_sign.bp_systolic < 90:
        alerts.append(("Hypotension: Sys < 90", Alert.Severity.HIGH))

    # Temperature
    if vital_sign.temperature > 38.0:
        alerts.append(("Fever: Temp > 38C", Alert.Severity.MEDIUM))

    # Consciousness
    if vital_sign.consciousness != "Alert":
        alerts.append((f"Consciousness Altered: {vital_sign.consciousness}", Alert.Severity.HIGH))

    for msg, severity in alerts:
        Alert.objects.create(
            patient=patient,
            severity=severity,
            message=msg,
            status=Alert.Status.UNRESOLVED
        )
    return len(alerts) > 0
