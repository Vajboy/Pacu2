from rest_framework import viewsets, permissions
from .models import Instruction
from .serializers import InstructionSerializer

class InstructionViewSet(viewsets.ModelViewSet):
    queryset = Instruction.objects.all().order_by('-timestamp')
    serializer_class = InstructionSerializer
    filterset_fields = ['patient', 'doctor']

    def perform_create(self, serializer):
        serializer.save(doctor=self.request.user)
