from django.db import models
from django.conf import settings
from patients.models import Patient

class Instruction(models.Model):
    patient = models.ForeignKey(Patient, on_delete=models.CASCADE, related_name='instructions')
    doctor = models.ForeignKey(settings.AUTH_USER_MODEL, on_delete=models.CASCADE, related_name='issued_instructions')
    instruction_text = models.TextField()
    timestamp = models.DateTimeField(auto_now_add=True)
    is_active = models.BooleanField(default=True)

    def __str__(self):
        return f"Instruction for {self.patient.full_name} by {self.doctor.username}"
