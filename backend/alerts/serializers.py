from rest_framework import serializers
from .models import Alert

class AlertSerializer(serializers.ModelSerializer):
    patient_name = serializers.CharField(source='patient.full_name', read_only=True)

    class Meta:
        model = Alert
        fields = '__all__'
