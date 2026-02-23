from django.db import models
from patients.models import Patient

class Alert(models.Model):
    class Severity(models.TextChoices):
        LOW = 'LOW', 'Low'
        MEDIUM = 'MEDIUM', 'Medium'
        HIGH = 'HIGH', 'High'
        CRITICAL = 'CRITICAL', 'Critical'

    class Status(models.TextChoices):
        UNRESOLVED = 'UNRESOLVED', 'Unresolved'
        RESOLVED = 'RESOLVED', 'Resolved'

    patient = models.ForeignKey(Patient, on_delete=models.CASCADE, related_name='alerts')
    severity = models.CharField(max_length=20, choices=Severity.choices, default=Severity.MEDIUM)
    message = models.TextField()
    status = models.CharField(max_length=20, choices=Status.choices, default=Status.UNRESOLVED)
    timestamp = models.DateTimeField(auto_now_add=True)
    resolved_at = models.DateTimeField(null=True, blank=True)

    def __str__(self):
        return f"{self.severity} - {self.patient.full_name}"
