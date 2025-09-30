import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Veterinaria nuevaVeterinaria = new Veterinaria("Vida Animal", "Calle 30", "125689", 30000);

        nuevaVeterinaria.agregarMascota("Lola", "Perro", "Pincher", 11, "12345678", "Carlos");
        nuevaVeterinaria.agregarMascota("Cheque", "Perro", "San Bernardo", 5, "98765432", "Julian");

        JOptionPane.showMessageDialog(null, nuevaVeterinaria.obtenerListaMascotas());

        // Prueba CRUD
        nuevaVeterinaria.actualizarMascota("12345678", "Lola Actualizada", 12);
        nuevaVeterinaria.eliminarMascota("98765432");

        JOptionPane.showMessageDialog(null, nuevaVeterinaria.obtenerListaMascotas());
    }
}
