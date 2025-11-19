package com.gestion.empleados.service;

import com.gestion.empleados.model.Empleado;
import com.gestion.empleados.repository.EmpleadoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("EmpleadoService Unit Tests")
class EmpleadoServiceImplTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @InjectMocks
    private EmpleadoServiceImpl empleadoService;

    private Empleado empleado1;
    private Empleado empleado2;

    @BeforeEach
    void setUp() {
        // Arrange: Create test data
        empleado1 = createEmpleado(1L, "Juan", "Pérez", "Desarrollador", "Sucursal A", 5);
        empleado2 = createEmpleado(2L, "María", "González", "Gerente", "Sucursal B", 10);
    }

    // ==================== getAllEmpleados() Tests ====================

    @Test
    @DisplayName("getAllEmpleados() should return list of empleados when empleados exist")
    void getAllEmpleados_ShouldReturnListOfEmpleados_WhenEmpleadosExist() {
        // Arrange
        List<Empleado> expectedEmpleados = Arrays.asList(empleado1, empleado2);
        when(empleadoRepository.findAll()).thenReturn(expectedEmpleados);

        // Act
        List<Empleado> result = empleadoService.getAllEmpleados();

        // Assert
        assertAll(
                () -> assertNotNull(result, "Result should not be null"),
                () -> assertEquals(2, result.size(), "Should return 2 empleados"),
                () -> assertEquals(expectedEmpleados, result, "Should return the expected list"),
                () -> verify(empleadoRepository, times(1)).findAll());
    }

    @Test
    @DisplayName("getAllEmpleados() should return empty list when no empleados exist")
    void getAllEmpleados_ShouldReturnEmptyList_WhenNoEmpleadosExist() {
        // Arrange
        when(empleadoRepository.findAll()).thenReturn(Collections.emptyList());

        // Act
        List<Empleado> result = empleadoService.getAllEmpleados();

        // Assert
        assertAll(
                () -> assertNotNull(result, "Result should not be null"),
                () -> assertTrue(result.isEmpty(), "Result should be empty"),
                () -> verify(empleadoRepository, times(1)).findAll());
    }

    // ==================== addEmpleado() Tests ====================

    @Test
    @DisplayName("addEmpleado() should return saved empleado when valid empleado provided")
    void addEmpleado_ShouldReturnSavedEmpleado_WhenValidEmpleadoProvided() {
        // Arrange
        Empleado newEmpleado = createEmpleado(null, "Carlos", "Rodríguez", "Analista", "Sucursal C", 3);
        Empleado savedEmpleado = createEmpleado(3L, "Carlos", "Rodríguez", "Analista", "Sucursal C", 3);
        when(empleadoRepository.save(any(Empleado.class))).thenReturn(savedEmpleado);

        // Act
        Empleado result = empleadoService.addEmpleado(newEmpleado);

        // Assert
        assertAll(
                () -> assertNotNull(result, "Result should not be null"),
                () -> assertEquals(3L, result.getLegajo(), "Legajo should be assigned"),
                () -> assertEquals("Carlos", result.getNombreEmpleado(), "Name should match"),
                () -> assertEquals("Rodríguez", result.getApellidoEmpleado(), "Last name should match"),
                () -> assertEquals("Analista", result.getCargo(), "Position should match"),
                () -> assertEquals("Sucursal C", result.getSucursal(), "Branch should match"),
                () -> assertEquals(3, result.getAntiguedadAnios(), "Seniority should match"),
                () -> verify(empleadoRepository, times(1)).save(newEmpleado));
    }

    @Test
    @DisplayName("addEmpleado() should call repository save when empleado provided")
    void addEmpleado_ShouldCallRepositorySave_WhenEmpleadoProvided() {
        // Arrange
        when(empleadoRepository.save(any(Empleado.class))).thenReturn(empleado1);

        // Act
        empleadoService.addEmpleado(empleado1);

        // Assert
        verify(empleadoRepository, times(1)).save(empleado1);
    }

    // ==================== getEmpleadoByLegajo() Tests ====================

    @Test
    @DisplayName("getEmpleadoByLegajo() should return empleado when legajo exists")
    void getEmpleadoByLegajo_ShouldReturnEmpleado_WhenLegajoExists() {
        // Arrange
        Long legajo = 1L;
        when(empleadoRepository.findByLegajo(legajo)).thenReturn(empleado1);

        // Act
        Empleado result = empleadoService.getEmpleadoByLegajo(legajo);

        // Assert
        assertAll(
                () -> assertNotNull(result, "Result should not be null"),
                () -> assertEquals(legajo, result.getLegajo(), "Legajo should match"),
                () -> assertEquals("Juan", result.getNombreEmpleado(), "Name should match"),
                () -> assertEquals("Pérez", result.getApellidoEmpleado(), "Last name should match"),
                () -> verify(empleadoRepository, times(1)).findByLegajo(legajo));
    }

    @Test
    @DisplayName("getEmpleadoByLegajo() should return null when legajo does not exist")
    void getEmpleadoByLegajo_ShouldReturnNull_WhenLegajoDoesNotExist() {
        // Arrange
        Long nonExistentLegajo = 999L;
        when(empleadoRepository.findByLegajo(nonExistentLegajo)).thenReturn(null);

        // Act
        Empleado result = empleadoService.getEmpleadoByLegajo(nonExistentLegajo);

        // Assert
        assertAll(
                () -> assertNull(result, "Result should be null for non-existent legajo"),
                () -> verify(empleadoRepository, times(1)).findByLegajo(nonExistentLegajo));
    }

    // ==================== deleteEmpleado() Tests ====================

    @Test
    @DisplayName("deleteEmpleado() should call repository deleteById when legajo provided")
    void deleteEmpleado_ShouldCallRepositoryDeleteById_WhenLegajoProvided() {
        // Arrange
        Long legajo = 1L;
        doNothing().when(empleadoRepository).deleteById(legajo);

        // Act
        empleadoService.deleteEmpleado(legajo);

        // Assert
        verify(empleadoRepository, times(1)).deleteById(legajo);
    }

    @Test
    @DisplayName("deleteEmpleado() should not throw exception when valid legajo provided")
    void deleteEmpleado_ShouldNotThrowException_WhenValidLegajoProvided() {
        // Arrange
        Long legajo = 1L;
        doNothing().when(empleadoRepository).deleteById(legajo);

        // Act & Assert
        assertDoesNotThrow(() -> empleadoService.deleteEmpleado(legajo),
                "Should not throw exception when deleting with valid legajo");
        verify(empleadoRepository, times(1)).deleteById(legajo);
    }

    // ==================== Helper Methods ====================

    /**
     * Helper method to create Empleado instances for testing
     */
    private Empleado createEmpleado(Long legajo, String nombre, String apellido,
            String cargo, String sucursal, int antiguedad) {
        Empleado empleado = new Empleado();
        empleado.setLegajo(legajo);
        empleado.setNombreEmpleado(nombre);
        empleado.setApellidoEmpleado(apellido);
        empleado.setCargo(cargo);
        empleado.setSucursal(sucursal);
        empleado.setAntiguedadAnios(antiguedad);
        return empleado;
    }
}
