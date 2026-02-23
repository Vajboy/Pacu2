from django.db import models

class Patient(models.Model):
    class Gender(models.TextChoices):
        MALE = 'Male', 'Male'
        FEMALE = 'Female', 'Female'
        OTHER = 'Other', 'Other'

    class Status(models.TextChoices):
        ADMITTED = 'ADMITTED', 'Admitted'
        RECOVERING = 'RECOVERING', 'Recovering'
        DISCHARGED = 'DISCHARGED', 'Discharged'
        CRITICAL = 'CRITICAL', 'Critical'

    full_name = models.CharField(max_length=255)
    age = models.IntegerField()
    gender = models.CharField(max_length=10, choices=Gender.choices)
    surgery_type = models.CharField(max_length=255)
    bed_number = models.CharField(max_length=50, blank=True, null=True)
    status = models.CharField(max_length=50, choices=Status.choices, default=Status.ADMITTED)
    admission_time = models.DateTimeField(auto_now_add=True)
    discharge_time = models.DateTimeField(null=True, blank=True)

    def __str__(self):
        return f"{self.full_name} ({self.status})"
