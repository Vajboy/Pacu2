from django.contrib import admin
from django.urls import path, include
from rest_framework import permissions
from drf_yasg.views import get_schema_view
from drf_yasg import openapi

schema_view = get_schema_view(
   openapi.Info(
      title="Pacu2 API",
      default_version='v1',
      description="API for Post-Anaesthesia Recovery Monitoring",
      terms_of_service="https://www.google.com/policies/terms/",
      contact=openapi.Contact(email="contact@pacu.local"),
      license=openapi.License(name="BSD License"),
   ),
   public=True,
   permission_classes=(permissions.AllowAny,),
)

urlpatterns = [
    path('admin/', admin.site.urls),
    path('api/auth/', include('users.urls')),
    path('api/patients/', include('patients.urls')),
    path('api/', include('vitals.urls')),
    path('api/alerts/', include('alerts.urls')),
    path('api/instructions/', include('instructions.urls')),
    
    # Swagger
    path('swagger<format>/', schema_view.without_ui(cache_timeout=0), name='schema-json'),
    path('swagger/', schema_view.with_ui('swagger', cache_timeout=0), name='schema-swagger-ui'),
    path('redoc/', schema_view.with_ui('redoc', cache_timeout=0), name='schema-redoc'),
]
