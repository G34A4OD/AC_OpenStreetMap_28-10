# Aplicación Android con OpenStreetMap

Esta aplicación permite crear y gestionar ubicaciones en un mapa usando OpenStreetMap con dos fragments principales.

## Características

- **Fragment de Formulario**: Permite registrar información de ubicaciones
- **Fragment de Mapa**: Muestra el mapa interactivo con OpenStreetMap
- **Markers de colores**: Soporte para markers rojos, azules y verdes
- **Persistencia de datos**: Las ubicaciones se guardan usando SharedPreferences
- **Comunicación entre fragments**: Los fragments se comunican a través de interfaces

## Funcionalidades

### Formulario de Registro
- Campo de nombre (obligatorio)
- Campo de descripción
- Selector de color para el marker
- Visualización de coordenadas en tiempo real
- Botón para guardar la ubicación

### Mapa Interactivo
- Mapa de OpenStreetMap centrado en Santa Cruz, Bolivia
- Toque en el mapa para colocar un marker temporal
- Markers de diferentes colores según la selección
- Visualización de ubicaciones guardadas
- Zoom y navegación táctil

## Estructura del Proyecto

```
app/src/main/java/com/example/ac_openstreetmap_28_10/
├── MainActivity.java                    # Activity principal
├── fragments/
│   ├── FormularioFragment.java          # Fragment del formulario
│   └── MapaFragment.java                # Fragment del mapa
└── models/
    └── Ubicacion.java                   # Modelo de datos
```

## Cómo usar la aplicación

1. **Seleccionar ubicación**: Toca en el mapa para colocar un marker
2. **Llenar formulario**: Completa el nombre, descripción y selecciona un color
3. **Guardar**: Presiona el botón "Guardar Ubicación"
4. **Ver resultado**: La ubicación aparecerá como marker permanente en el mapa

## Tecnologías utilizadas

- **Android SDK**: Framework de desarrollo Android
- **OSMDroid**: Librería para OpenStreetMap en Android
- **Fragments**: Componentes de UI reutilizables
- **SharedPreferences**: Persistencia de datos simple
- **Java**: Lenguaje de programación

## Permisos requeridos

- `INTERNET`: Para cargar tiles del mapa
- `ACCESS_NETWORK_STATE`: Para verificar conectividad
- `ACCESS_FINE_LOCATION`: Para ubicación precisa
- `ACCESS_COARSE_LOCATION`: Para ubicación aproximada
- `WRITE_EXTERNAL_STORAGE`: Para cache del mapa
