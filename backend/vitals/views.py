from rest_framework import viewsets, status
from rest_framework.response import Response
from .models import VitalSign
from .serializers import VitalSignSerializer
from .services import check_vitals_thresholds

class VitalSignViewSet(viewsets.ModelViewSet):
    queryset = VitalSign.objects.all().order_by('-timestamp')
    serializer_class = VitalSignSerializer

    def perform_create(self, serializer):
        vital_sign = serializer.save(nurse=self.request.user)
        check_vitals_thresholds(vital_sign)
