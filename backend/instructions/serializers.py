from rest_framework import serializers
from .models import Instruction

class InstructionSerializer(serializers.ModelSerializer):
    doctor_name = serializers.CharField(source='doctor.get_full_name', read_only=True)

    class Meta:
        model = Instruction
        fields = '__all__'
        read_only_fields = ('doctor', 'timestamp')
