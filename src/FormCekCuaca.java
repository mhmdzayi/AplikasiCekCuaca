import java.awt.Image;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.concurrent.ExecutionException;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import org.json.*; 

public class FormCekCuaca extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormCekCuaca.class.getName());

    // GANTI DENGAN API KEY ANDA!
    private static final String API_KEY = "e1c24129b753441668b1850d02e17ef2";

    // Model untuk JTable
    private DefaultTableModel tableModel;

    // File untuk menyimpan favorit
    private final String FAVORITES_FILE = "favorites.txt";
    
    /**
     * Creates new form FormCekCuaca
     */
    public FormCekCuaca() {
        initComponents();
    tableModel = new DefaultTableModel(
            new Object[]{"Kota", "Tanggal", "Suhu (°C)", "Kondisi"}, 0
    );
    jTableDataTersimpan.setModel(tableModel);

    // Muat favorit saat aplikasi dimulai
    muatFavorit();
    }
    
    // SwingWorker untuk menangani API call di background thread
private class CekCuacaWorker extends SwingWorker<JSONObject, Void> {

    private String kota;

    public CekCuacaWorker(String kota) {
        this.kota = kota;
    }

    @Override
    protected JSONObject doInBackground() throws Exception {
        // 1. Buat URL
        String urlString = String.format(
                "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric&lang=id",
                kota, API_KEY);
        URL url = new URL(urlString);

        // 2. Buka Koneksi
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        // 3. Baca Response
        if (conn.getResponseCode() != 200) {
            // Jika kota tidak ditemukan atau error
            throw new RuntimeException("Gagal mengambil data cuaca: " + conn.getResponseMessage());
        }

        StringBuilder content;
        try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            String inputLine;
            content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
        }
        conn.disconnect();

        // 4. Parse JSON
        return new JSONObject(content.toString());
    }

    @Override
    protected void done() {
        try {
            // 5. Ambil hasil dari doInBackground()
            JSONObject data = get();

            // 6. Ekstrak data yang kita perlukan
            String namaKota = data.getString("name");
            double suhu = data.getJSONObject("main").getDouble("temp");

            JSONArray weatherArray = data.getJSONArray("weather");
            String deskripsi = weatherArray.getJSONObject(0).getString("description");
            String iconCode = weatherArray.getJSONObject(0).getString("icon");

            // 7. Update GUI (Ini aman karena 'done()' berjalan di thread GUI)
            updateTampilanCuaca(namaKota, suhu, deskripsi, iconCode);

        } catch (InterruptedException | ExecutionException | JSONException e) {
           JOptionPane.showMessageDialog(FormCekCuaca.this,
                    "Error: " + e.getMessage(), "Error API", JOptionPane.ERROR_MESSAGE);
            jLabelDeskripsi.setText("Kondisi: Gagal memuat data");
            jLabelSuhu.setText("Suhu: - °C");
            jLabelIconCuaca.setIcon(null);
        }
    }
}

// Metode helper untuk update GUI
private void updateTampilanCuaca(String kota, double suhu, String deskripsi, String iconCode) {
    jLabelSuhu.setText(String.format("Suhu : %.1f °C", suhu));
    jLabelDeskripsi.setText("Kondisi : " + deskripsi);

    try {
        // Ambil gambar icon dari URL [cite: 10]
        URL iconUrl = new URL("https://openweathermap.org/img/wn/" + iconCode + "@2x.png");
        Image image = ImageIO.read(iconUrl);
        jLabelIconCuaca.setIcon(new ImageIcon(image));
    } catch (IOException e) {
        jLabelIconCuaca.setText("(Gagal memuat icon)");
    }

    // Variasi: Tambahkan ke JTable
    String tanggal = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
    tableModel.addRow(new Object[]{kota, tanggal, suhu, deskripsi});
}

private void muatFavorit() {
    File file = new File(FAVORITES_FILE);
    jComboBoxLokasi.addItem("Pilih Favorit..."); // Item default
    if (file.exists()) {
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                jComboBoxLokasi.addItem(scanner.nextLine());
            }
        } catch (IOException e) {
            System.err.println("Gagal memuat favorit: " + e.getMessage());
        }
    }
}

private void simpanFavorit() {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FAVORITES_FILE))) {
        // Mulai dari 1 untuk skip "Pilih Favorit..."
        for (int i = 1; i < jComboBoxLokasi.getItemCount(); i++) {
            writer.write(jComboBoxLokasi.getItemAt(i));
            writer.newLine();
        }
    } catch (IOException e) {
        System.err.println("Gagal menyimpan favorit: " + e.getMessage());
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTableDataTersimpan = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jComboBoxLokasi = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jTextFieldKotaBaru = new javax.swing.JTextField();
        jButtonCekCuaca = new javax.swing.JButton();
        jButtonTambahFavorit = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabelIconCuaca = new javax.swing.JLabel();
        jLabelDeskripsi = new javax.swing.JLabel();
        jLabelSuhu = new javax.swing.JLabel();
        jButtonMuatData = new javax.swing.JButton();
        jButtonSimpanData = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 153));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Daftar Hasil", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Cambria", 1, 14))); // NOI18N
        jPanel1.setLayout(new java.awt.BorderLayout());

        jTableDataTersimpan.setBackground(new java.awt.Color(204, 255, 204));
        jTableDataTersimpan.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jTableDataTersimpan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTableDataTersimpan);

        jPanel1.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel2.setBackground(new java.awt.Color(242, 243, 112));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Pilih Kota", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Cambria", 1, 14))); // NOI18N
        jPanel2.setLayout(new java.awt.GridLayout(3, 3, 5, 5));

        jLabel1.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jLabel1.setText("Pilih Lokasi Favorit:");
        jPanel2.add(jLabel1);

        jComboBoxLokasi.setBackground(new java.awt.Color(255, 229, 172));
        jComboBoxLokasi.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jComboBoxLokasi.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBoxLokasiItemStateChanged(evt);
            }
        });
        jComboBoxLokasi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxLokasiActionPerformed(evt);
            }
        });
        jPanel2.add(jComboBoxLokasi);

        jLabel2.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jLabel2.setText("Masukkan Kota Baru:");
        jPanel2.add(jLabel2);

        jTextFieldKotaBaru.setBackground(new java.awt.Color(255, 229, 172));
        jTextFieldKotaBaru.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jPanel2.add(jTextFieldKotaBaru);

        jButtonCekCuaca.setBackground(new java.awt.Color(255, 255, 0));
        jButtonCekCuaca.setFont(new java.awt.Font("Cambria", 1, 12)); // NOI18N
        jButtonCekCuaca.setText("Cek Cuaca");
        jButtonCekCuaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCekCuacaActionPerformed(evt);
            }
        });
        jPanel2.add(jButtonCekCuaca);

        jButtonTambahFavorit.setBackground(new java.awt.Color(255, 231, 43));
        jButtonTambahFavorit.setFont(new java.awt.Font("Cambria", 1, 12)); // NOI18N
        jButtonTambahFavorit.setText("Tambah ke Favorit");
        jButtonTambahFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonTambahFavoritActionPerformed(evt);
            }
        });
        jPanel2.add(jButtonTambahFavorit);

        jPanel3.setBackground(new java.awt.Color(242, 243, 112));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)), "Hasil Cuaca", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Cambria", 1, 14))); // NOI18N
        jPanel3.setLayout(new java.awt.GridLayout(3, 0, 0, 5));

        jLabelIconCuaca.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jLabelIconCuaca.setText("Cuaca");
        jPanel3.add(jLabelIconCuaca);

        jLabelDeskripsi.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jLabelDeskripsi.setText("Kondisi :");
        jPanel3.add(jLabelDeskripsi);

        jLabelSuhu.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        jLabelSuhu.setText("Suhu : ");
        jPanel3.add(jLabelSuhu);

        jButtonMuatData.setBackground(new java.awt.Color(255, 204, 204));
        jButtonMuatData.setFont(new java.awt.Font("Cambria", 1, 12)); // NOI18N
        jButtonMuatData.setText("Muat Data");
        jButtonMuatData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonMuatDataActionPerformed(evt);
            }
        });

        jButtonSimpanData.setBackground(new java.awt.Color(204, 204, 255));
        jButtonSimpanData.setFont(new java.awt.Font("Cambria", 1, 12)); // NOI18N
        jButtonSimpanData.setText("Simpan Data");
        jButtonSimpanData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSimpanDataActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        jLabel3.setText("Aplikasi Cek Cuaca");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonSimpanData)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 181, Short.MAX_VALUE)
                        .addComponent(jButtonMuatData))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(218, 218, 218))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonSimpanData)
                            .addComponent(jButtonMuatData)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonSimpanDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSimpanDataActionPerformed
    String csvFile = "data_cuaca.csv";
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {
        // Tulis Header pakai titik koma
        writer.write("Kota;Tanggal;Suhu;Kondisi\n");

        // Tulis Data dari JTable
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String kota = (String) tableModel.getValueAt(i, 0);
            String tanggal = (String) tableModel.getValueAt(i, 1);
            Double suhu = (Double) tableModel.getValueAt(i, 2);
            String kondisi = (String) tableModel.getValueAt(i, 3);

            // Simpan pakai titik koma
            writer.write(String.format("%s;%s;%.1f;%s\n", kota, tanggal, suhu, kondisi));
        }
        JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke " + csvFile);
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Gagal menyimpan file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_jButtonSimpanDataActionPerformed

    private void jButtonCekCuacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCekCuacaActionPerformed
        String kota = jTextFieldKotaBaru.getText().trim();
        if (!kota.isEmpty()) {
            new CekCuacaWorker(kota).execute();
        } else {
            JOptionPane.showMessageDialog(this, "Silakan masukkan nama kota.");
        }
    }//GEN-LAST:event_jButtonCekCuacaActionPerformed

    private void jButtonTambahFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonTambahFavoritActionPerformed
        String kotaBaru = jTextFieldKotaBaru.getText().trim();
        if (!kotaBaru.isEmpty()) {
            // Cek duplikat
            boolean exists = false;
            for (int i = 0; i < jComboBoxLokasi.getItemCount(); i++) {
                if (jComboBoxLokasi.getItemAt(i).equals(kotaBaru)) {
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                jComboBoxLokasi.addItem(kotaBaru);
                jComboBoxLokasi.setSelectedItem(kotaBaru);
                simpanFavorit(); // Panggil fungsi simpan
                JOptionPane.showMessageDialog(this, kotaBaru + " telah ditambahkan ke favorit.");
            } else {
                JOptionPane.showMessageDialog(this, kotaBaru + " sudah ada di daftar favorit.");
            }
        }
    }//GEN-LAST:event_jButtonTambahFavoritActionPerformed

    private void jButtonMuatDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonMuatDataActionPerformed
        String csvFile = "data_cuaca.csv";
        File file = new File(csvFile);

        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "File data_cuaca.csv tidak ditemukan.");
            return;
        }

        tableModel.setRowCount(0); // Bersihkan tabel

        try (Scanner scanner = new Scanner(file)) {
            // Lewati header
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(";"); // Baca pakai titik koma

                if (data.length == 4) { // Cek 4 kolom
                    String kota = data[0];
                    String tanggal = data[1];

                    // === INI PERBAIKANNYA ===
                    // 1. Ambil string suhu (cth: "25,4")
                    String suhuString = data[2];

                    String suhuStringTitik = suhuString.replace(",", "."); 
                    Double suhu = Double.valueOf(suhuStringTitik);
                    // =======================

                    String kondisi = data[3];

                    tableModel.addRow(new Object[]{kota, tanggal, suhu, kondisi});
                }
            }
            JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari " + csvFile);
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButtonMuatDataActionPerformed

    private void jComboBoxLokasiItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxLokasiItemStateChanged
        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
            String kota = (String) jComboBoxLokasi.getSelectedItem();
            if (kota != null && !kota.equals("Pilih Favorit...")) {
                new CekCuacaWorker(kota).execute();

                // Sinkronkan ke text field juga
                jTextFieldKotaBaru.setText(kota);
            }
        }
    }//GEN-LAST:event_jComboBoxLokasiItemStateChanged

    private void jComboBoxLokasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxLokasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxLokasiActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormCekCuaca().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonCekCuaca;
    private javax.swing.JButton jButtonMuatData;
    private javax.swing.JButton jButtonSimpanData;
    private javax.swing.JButton jButtonTambahFavorit;
    private javax.swing.JComboBox<String> jComboBoxLokasi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabelDeskripsi;
    private javax.swing.JLabel jLabelIconCuaca;
    private javax.swing.JLabel jLabelSuhu;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableDataTersimpan;
    private javax.swing.JTextField jTextFieldKotaBaru;
    // End of variables declaration//GEN-END:variables
}
