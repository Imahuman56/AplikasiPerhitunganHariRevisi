import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;

public class DayCounterFrame extends JFrame {

    private JComboBox<String> comboMonth;
    private JSpinner spinnerYear;
    private JButton btnHitung;
    private JLabel lblResult;

    public DayCounterFrame() {
        setTitle("Aplikasi Perhitungan Hari");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Komponen GUI
        JLabel lblTitle = new JLabel("Aplikasi Perhitungan Hari", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        JLabel lblMonth = new JLabel("Pilih Bulan:");
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(lblMonth, gbc);

        String[] months = new java.text.DateFormatSymbols(new Locale("id")).getMonths();
        comboMonth = new JComboBox<>(months);
        gbc.gridx = 1;
        panel.add(comboMonth, gbc);

        JLabel lblYear = new JLabel("Tahun:");
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(lblYear, gbc);

        spinnerYear = new JSpinner(new SpinnerNumberModel(2025, 1900, 2100, 1));
        gbc.gridx = 1;
        panel.add(spinnerYear, gbc);

        btnHitung = new JButton("Hitung");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnHitung, gbc);

        lblResult = new JLabel("", SwingConstants.CENTER);
        lblResult.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridy = 4;
        panel.add(lblResult, gbc);

        add(panel);

        // Event: tombol Hitung
        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hitungHari();
            }
        });

        // Event tambahan: ubah hasil otomatis saat spinner berubah
        spinnerYear.addChangeListener(e -> hitungHari());
    }

    private void hitungHari() {
        int monthIndex = comboMonth.getSelectedIndex() + 1;
        int year = (int) spinnerYear.getValue();

        YearMonth ym = YearMonth.of(year, monthIndex);
        int jumlahHari = ym.lengthOfMonth();
        LocalDate first = ym.atDay(1);
        LocalDate last = ym.atEndOfMonth();

        String namaBulan = first.getMonth().getDisplayName(TextStyle.FULL, new Locale("id"));
        lblResult.setText(
                String.format("<html>Bulan <b>%s</b> %d memiliki <b>%d</b> hari.<br>Dari %s sampai %s</html>",
                        namaBulan, year, jumlahHari, first.toString(), last.toString())
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DayCounterFrame().setVisible(true));
    }
}
