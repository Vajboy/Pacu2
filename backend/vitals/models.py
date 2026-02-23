from django.db import models
from django.conf import settings
from patients.models import Patient

class VitalSign(models.Model):
    patient = models.ForeignKey(Patient, on_delete=models.CASCADE, related_name='vitals')
    nurse = models.ForeignKey(settings.AUTH_USER_MODEL, on_delete=models.SET_NULL, null=True, related_name='recorded_vitals')
    
    heart_rate = models.IntegerField()
    bp_systolic = models.IntegerField()
    bp_diastolic = models.IntegerField()
    spo2 = models.IntegerField()
    resp_rate = models.IntegerField()
    temperature = models.FloatField()
    consciousness = models.CharField(max_length=50, default="Alert") # Alert, Voice, Pain, Unresponsive
    
    timestamp = models.DateTimeField(auto_now_add=True)

    def __str__(self):
        return f"{self.patient.full_name} - {self.timestamp}"
