package laboratorio.presentacion;

import laboratorio.entidades.Acceso;
import laboratorio.entidades.Usuario;
import laboratorio.logicanegocio.AccesoService;
import laboratorio.logicanegocio.UsuarioService;
import laboratorio.util.IconoUtil;
import laboratorio.util.PdfExporter;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.io.File;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private UsuarioService usuarioService;
    private AccesoService accesoService;

    private JTextField txtIdUsuario;
    private JTextField txtNombreUsuario;
    private JComboBox<String> cmbRolUsuario;

    private JTable tablaUsuarios;
    private DefaultTableModel modeloTablaUsuarios;

    private JTextField txtIdEntradaSalida;
    private JTextArea areaAccesos;

    private JTextField txtIdReporte;
    private JTextArea areaReportes;

    public VentanaPrincipal() {
        usuarioService = new UsuarioService();
        accesoService = new AccesoService();

        setTitle("Sistema de Control de Acceso a Laboratorio");
        setSize(950, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        IconoUtil.mostrarErrorSiNoCarga();

        if (IconoUtil.obtenerIconoVentana() != null) {
            setIconImage(IconoUtil.obtenerIconoVentana());
        }

        inicializarComponentes();
        consultarUsuarios();
    }

    private void inicializarComponentes() {
        JPanel contenedorPrincipal = new JPanel(new BorderLayout(10, 10));
        contenedorPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        contenedorPrincipal.setBackground(new Color(245, 247, 250));

        contenedorPrincipal.add(crearEncabezado(), BorderLayout.NORTH);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Usuarios", crearPanelUsuarios());
        pestanas.addTab("Accesos", crearPanelAccesos());
        pestanas.addTab("Reportes", crearPanelReportes());

        contenedorPrincipal.add(pestanas, BorderLayout.CENTER);

        add(contenedorPrincipal);
    }

    private JPanel crearEncabezado() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(245, 247, 250));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 215, 223)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblLogo = new JLabel();
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);

        if (IconoUtil.obtenerLogoEncabezado(96, 96) != null) {
            lblLogo.setIcon(IconoUtil.obtenerLogoEncabezado(96, 96));
        }

        JLabel lblTitulo = new JLabel("Sistema de Control de Acceso a Laboratorio");
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setForeground(new Color(33, 43, 54));

        JLabel lblSubtitulo = new JLabel("Gestión de usuarios, accesos y reportes");
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblSubtitulo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblSubtitulo.setForeground(new Color(90, 103, 120));

        panel.add(lblLogo);
        panel.add(Box.createVerticalStrut(8));
        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(4));
        panel.add(lblSubtitulo);

        return panel;
    }

    private JPanel crearPanelUsuarios() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new java.awt.GridLayout(4, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Gestión de Usuarios"));

        txtIdUsuario = new JTextField();
        txtNombreUsuario = new JTextField();
        cmbRolUsuario = new JComboBox<>(new String[]{"Estudiante", "Docente"});

        formulario.add(new JLabel("ID:"));
        formulario.add(txtIdUsuario);
        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombreUsuario);
        formulario.add(new JLabel("Rol:"));
        formulario.add(cmbRolUsuario);

        JButton btnRegistrar = new JButton("Registrar Usuario");
        JButton btnEliminar = new JButton("Eliminar Usuario");

        formulario.add(btnRegistrar);
        formulario.add(btnEliminar);

        modeloTablaUsuarios = new DefaultTableModel(new Object[]{"ID", "Nombre", "Rol"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaUsuarios = new JTable(modeloTablaUsuarios);
        tablaUsuarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        tablaUsuarios.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarUsuarioSeleccionado();
            }
        });

        JScrollPane scroll = new JScrollPane(tablaUsuarios);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de Usuarios"));

        JButton btnConsultar = new JButton("Consultar Usuarios");
        JButton btnExportarPdf = new JButton("Exportar Usuario a PDF");

        btnRegistrar.addActionListener(e -> registrarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
        btnConsultar.addActionListener(e -> consultarUsuarios());
        btnExportarPdf.addActionListener(e -> exportarUsuarioPdf());

        JPanel sur = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));
        sur.add(btnConsultar);
        sur.add(btnExportarPdf);

        panel.add(formulario, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(sur, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearPanelAccesos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new java.awt.GridLayout(2, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Registro de Accesos"));

        txtIdEntradaSalida = new JTextField();

        formulario.add(new JLabel("ID Usuario:"));
        formulario.add(txtIdEntradaSalida);

        JButton btnEntrada = new JButton("Registrar Entrada");
        JButton btnSalida = new JButton("Registrar Salida");

        formulario.add(btnEntrada);
        formulario.add(btnSalida);

        areaAccesos = new JTextArea();
        areaAccesos.setEditable(false);
        areaAccesos.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(areaAccesos);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        btnEntrada.addActionListener(e -> registrarEntrada());
        btnSalida.addActionListener(e -> registrarSalida());

        panel.add(formulario, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelReportes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formulario = new JPanel(new java.awt.GridLayout(2, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Consultas y Reportes"));

        txtIdReporte = new JTextField();

        formulario.add(new JLabel("ID Usuario:"));
        formulario.add(txtIdReporte);

        JButton btnHistorial = new JButton("Ver Historial");
        JButton btnTiempoTotal = new JButton("Ver Tiempo Total");

        formulario.add(btnHistorial);
        formulario.add(btnTiempoTotal);

        areaReportes = new JTextArea();
        areaReportes.setEditable(false);
        areaReportes.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(areaReportes);
        scroll.setBorder(BorderFactory.createTitledBorder("Reporte"));

        btnHistorial.addActionListener(e -> mostrarHistorial());
        btnTiempoTotal.addActionListener(e -> mostrarTiempoTotal());

        panel.add(formulario, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void registrarUsuario() {
        try {
            int id = Integer.parseInt(txtIdUsuario.getText().trim());
            String nombre = txtNombreUsuario.getText().trim();
            String rol = cmbRolUsuario.getSelectedItem().toString();

            String resultado = usuarioService.registrarUsuario(id, nombre, rol);
            JOptionPane.showMessageDialog(this, resultado);

            limpiarCamposUsuario();
            consultarUsuarios();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: el ID debe ser un número entero.");
        }
    }

    private void eliminarUsuario() {
        try {
            int id = Integer.parseInt(txtIdUsuario.getText().trim());
            String resultado = usuarioService.eliminarUsuario(id);
            JOptionPane.showMessageDialog(this, resultado);

            limpiarCamposUsuario();
            consultarUsuarios();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: ingrese un ID válido para eliminar.");
        }
    }

    private void consultarUsuarios() {
        List<Usuario> usuarios = usuarioService.listarUsuarios();
        modeloTablaUsuarios.setRowCount(0);

        for (Usuario usuario : usuarios) {
            modeloTablaUsuarios.addRow(new Object[]{
                    usuario.getId(),
                    usuario.getNombre(),
                    usuario.getRol()
            });
        }
    }

    private void cargarUsuarioSeleccionado() {
        int fila = tablaUsuarios.getSelectedRow();

        if (fila >= 0) {
            String id = modeloTablaUsuarios.getValueAt(fila, 0).toString();
            String nombre = modeloTablaUsuarios.getValueAt(fila, 1).toString();
            String rol = modeloTablaUsuarios.getValueAt(fila, 2).toString();

            txtIdUsuario.setText(id);
            txtNombreUsuario.setText(nombre);
            cmbRolUsuario.setSelectedItem(rol);

            txtIdEntradaSalida.setText(id);
            txtIdReporte.setText(id);
        }
    }

    private void registrarEntrada() {
        try {
            int id = Integer.parseInt(txtIdEntradaSalida.getText().trim());
            String resultado = accesoService.registrarEntrada(id);
            areaAccesos.setText(resultado);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: el ID debe ser un número entero.");
        }
    }

    private void registrarSalida() {
        try {
            int id = Integer.parseInt(txtIdEntradaSalida.getText().trim());
            String resultado = accesoService.registrarSalida(id);
            areaAccesos.setText(resultado);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: el ID debe ser un número entero.");
        }
    }

    private void mostrarHistorial() {
        try {
            int id = Integer.parseInt(txtIdReporte.getText().trim());
            Usuario usuario = usuarioService.buscarUsuarioPorId(id);

            areaReportes.setText("");

            if (usuario == null) {
                areaReportes.setText("Error: el usuario no existe.");
                return;
            }

            List<Acceso> accesos = accesoService.obtenerHistorialPorUsuario(id);

            areaReportes.append("Usuario: " + usuario.getNombre() + " (" + usuario.getRol() + ")\n\n");

            if (accesos.isEmpty()) {
                areaReportes.append("No hay accesos registrados.");
                return;
            }

            for (Acceso acceso : accesos) {
                areaReportes.append(acceso.toString() + "\n");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: el ID debe ser un número entero.");
        }
    }

    private void mostrarTiempoTotal() {
        try {
            int id = Integer.parseInt(txtIdReporte.getText().trim());
            Usuario usuario = usuarioService.buscarUsuarioPorId(id);

            areaReportes.setText("");

            if (usuario == null) {
                areaReportes.setText("Error: el usuario no existe.");
                return;
            }

            areaReportes.append("Usuario: " + usuario.getNombre() + " (" + usuario.getRol() + ")\n\n");
            areaReportes.append(accesoService.calcularTiempoTotal(id));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: el ID debe ser un número entero.");
        }
    }

    private void exportarUsuarioPdf() {
        try {
            String idTexto = txtIdUsuario.getText().trim();

            if (idTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla o ingrese un ID.");
                return;
            }

            int id = Integer.parseInt(idTexto);
            Usuario usuario = usuarioService.buscarUsuarioPorId(id);

            if (usuario == null) {
                JOptionPane.showMessageDialog(this, "Error: el usuario no existe.");
                return;
            }

            List<Acceso> accesos = accesoService.obtenerHistorialPorUsuario(id);
            String tiempoTotal = accesoService.calcularTiempoTotal(id);

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar reporte PDF");
            fileChooser.setSelectedFile(new File("reporte_usuario_" + id + ".pdf"));

            int opcion = fileChooser.showSaveDialog(this);

            if (opcion == JFileChooser.APPROVE_OPTION) {
                String ruta = fileChooser.getSelectedFile().getAbsolutePath();

                if (!ruta.toLowerCase().endsWith(".pdf")) {
                    ruta += ".pdf";
                }

                PdfExporter.exportarReporteUsuario(ruta, usuario, accesos, tiempoTotal);
                JOptionPane.showMessageDialog(this, "PDF exportado correctamente.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: el ID debe ser un número entero.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al exportar PDF: " + e.getMessage());
        }
    }

    private void limpiarCamposUsuario() {
        txtIdUsuario.setText("");
        txtNombreUsuario.setText("");
        cmbRolUsuario.setSelectedIndex(0);
    }
}