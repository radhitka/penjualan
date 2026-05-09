package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import model.Barang;
import model.DetailTransaksi;
import model.Distributor;
import model.Konsumen;
import model.TransaksiPenjualan;
import service.BarangService;
import service.DetailTransaksiService;
import service.DistributorService;
import service.KonsumenService;
import service.TransaksiPenjualanService;

public class PenjualanFrame extends JFrame {

  private final KonsumenService konsumenService;
  private final DistributorService distributorService;
  private final BarangService barangService;
  private final DetailTransaksiService detailTransaksiService;
  private final TransaksiPenjualanService transaksiPenjualanService;

  private final DefaultTableModel konsumenTableModel;
  private final DefaultTableModel distributorTableModel;
  private final DefaultTableModel barangTableModel;
  private final DefaultTableModel transaksiTableModel;
  private final DefaultTableModel transaksiKeranjangTableModel;
  private final DefaultTableModel transaksiDetailTableModel;

  private final JTextField konsumenNamaField;
  private final JTextField konsumenAlamatField;
  private final JTextField konsumenTeleponField;

  private final JTextField distributorNamaField;
  private final JTextField distributorAlamatField;
  private final JTextField distributorTeleponField;

  private final JTextField barangNamaField;
  private final JTextField barangHargaField;
  private final JTextField barangStokField;
  private final JComboBox<DistributorOption> barangDistributorComboBox;

  private final JComboBox<KonsumenOption> transaksiKonsumenComboBox;
  private final JComboBox<BarangOption> transaksiBarangComboBox;
  private final JTextField transaksiJumlahField;
  private final JLabel transaksiTotalLabel;

  private final JTable konsumenTable;
  private final JTable distributorTable;
  private final JTable barangTable;
  private final JTable transaksiTable;
  private final JTable transaksiKeranjangTable;
  private final JTable transaksiDetailTable;

  private Integer selectedKonsumenId;
  private Integer selectedDistributorId;
  private Integer selectedBarangId;

  public PenjualanFrame() {
    this.konsumenService = new KonsumenService();
    this.distributorService = new DistributorService();
    this.barangService = new BarangService();
    this.detailTransaksiService = new DetailTransaksiService();
    this.transaksiPenjualanService = new TransaksiPenjualanService();

    this.konsumenTableModel = new DefaultTableModel(
        new Object[] { "ID", "Nama Konsumen", "Alamat", "No. Telp" }, 0);
    this.distributorTableModel = new DefaultTableModel(
        new Object[] { "ID", "Nama Distributor", "Alamat", "No. Telp" }, 0);
    this.barangTableModel = new DefaultTableModel(
        new Object[] { "ID", "Nama Barang", "Harga", "Stok", "Distributor" }, 0);
    this.transaksiTableModel = new DefaultTableModel(
        new Object[] { "ID", "Tanggal", "Konsumen", "Total Harga" }, 0);
    this.transaksiKeranjangTableModel = new DefaultTableModel(
        new Object[] { "ID Barang", "Barang", "Distributor", "Jumlah", "Harga", "Subtotal" }, 0);
    this.transaksiDetailTableModel = new DefaultTableModel(
        new Object[] { "ID Detail", "Barang", "Distributor", "Jumlah", "Harga Satuan", "Subtotal" }, 0);

    this.konsumenNamaField = new JTextField();
    this.konsumenAlamatField = new JTextField();
    this.konsumenTeleponField = new JTextField();

    this.distributorNamaField = new JTextField();
    this.distributorAlamatField = new JTextField();
    this.distributorTeleponField = new JTextField();

    this.barangNamaField = new JTextField();
    this.barangHargaField = new JTextField();
    this.barangStokField = new JTextField();
    this.barangDistributorComboBox = new JComboBox<>();

    this.transaksiKonsumenComboBox = new JComboBox<>();
    this.transaksiBarangComboBox = new JComboBox<>();
    this.transaksiJumlahField = new JTextField();
    this.transaksiTotalLabel = new JLabel("Total Keranjang: Rp 0");

    this.konsumenTable = new JTable(konsumenTableModel);
    this.distributorTable = new JTable(distributorTableModel);
    this.barangTable = new JTable(barangTableModel);
    this.transaksiTable = new JTable(transaksiTableModel);
    this.transaksiKeranjangTable = new JTable(transaksiKeranjangTableModel);
    this.transaksiDetailTable = new JTable(transaksiDetailTableModel);

    setTitle("Aplikasi Penjualan");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setSize(new Dimension(900, 600));
    setLocationRelativeTo(null);

    add(buildMainPanel());
    loadAllData();
  }

  private JPanel buildMainPanel() {
    JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
    mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

    JLabel titleLabel = new JLabel("Sistem Penjualan", SwingConstants.CENTER);
    mainPanel.add(titleLabel, BorderLayout.NORTH);

    JTabbedPane tabbedPane = new JTabbedPane();

    tabbedPane.addTab("Transaksi", buildTransaksiPanel());
    tabbedPane.addTab("Konsumen", buildKonsumenPanel());
    tabbedPane.addTab("Distributor", buildDistributorPanel());
    tabbedPane.addTab("Barang", buildBarangPanel());

    mainPanel.add(tabbedPane, BorderLayout.CENTER);
    return mainPanel;
  }

  private JPanel buildKonsumenPanel() {
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.add(buildFormPanel(
        new String[] { "Nama Konsumen", "Alamat", "No. Telepon" },
        new JComponent[] { konsumenNamaField, konsumenAlamatField, konsumenTeleponField },
        this::handleSimpanKonsumen,
        this::handleUpdateKonsumen,
        this::handleDeleteKonsumen,
        this::loadKonsumenData,
        this::resetKonsumenForm), BorderLayout.NORTH);

    configureSelection(konsumenTable, event -> populateKonsumenForm());
    panel.add(new JScrollPane(konsumenTable), BorderLayout.CENTER);
    return panel;
  }

  private JPanel buildDistributorPanel() {
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.add(buildFormPanel(
        new String[] { "Nama Distributor", "Alamat", "No. Telepon" },
        new JComponent[] { distributorNamaField, distributorAlamatField, distributorTeleponField },
        this::handleSimpanDistributor,
        this::handleUpdateDistributor,
        this::handleDeleteDistributor,
        this::loadDistributorData,
        this::resetDistributorForm), BorderLayout.NORTH);

    configureSelection(distributorTable, event -> populateDistributorForm());
    panel.add(new JScrollPane(distributorTable), BorderLayout.CENTER);
    return panel;
  }

  private JPanel buildBarangPanel() {
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.add(buildFormPanel(
        new String[] { "Nama Barang", "Harga", "Stok", "Distributor" },
        new JComponent[] { barangNamaField, barangHargaField, barangStokField, barangDistributorComboBox },
        this::handleSimpanBarang,
        this::handleUpdateBarang,
        this::handleDeleteBarang,
        this::loadBarangData,
        this::resetBarangForm), BorderLayout.NORTH);

    configureSelection(barangTable, event -> populateBarangForm());
    panel.add(new JScrollPane(barangTable), BorderLayout.CENTER);
    return panel;
  }

  private JPanel buildTransaksiPanel() {
    JPanel panel = new JPanel(new BorderLayout(12, 12));
    panel.add(buildTransaksiInputPanel(), BorderLayout.NORTH);

    configureSelection(transaksiTable, event -> loadSelectedTransaksiDetail());

    JScrollPane transaksiScrollPane = new JScrollPane(transaksiTable);
    transaksiScrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Transaksi"));

    JScrollPane detailScrollPane = new JScrollPane(transaksiDetailTable);
    detailScrollPane.setBorder(BorderFactory.createTitledBorder("Detail Transaksi"));

    JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, transaksiScrollPane, detailScrollPane);
    splitPane.setResizeWeight(0.6);

    JPanel listPanel = new JPanel(new BorderLayout());
    listPanel.setBorder(BorderFactory.createTitledBorder("List Transaksi Tersimpan"));
    listPanel.add(splitPane, BorderLayout.CENTER);
    panel.add(listPanel, BorderLayout.CENTER);
    return panel;
  }

  private JPanel buildTransaksiInputPanel() {
    JPanel wrapperPanel = new JPanel(new BorderLayout(8, 8));
    JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));

    formPanel.add(new JLabel("Konsumen"));
    formPanel.add(transaksiKonsumenComboBox);
    formPanel.add(new JLabel("Barang"));
    formPanel.add(transaksiBarangComboBox);
    formPanel.add(new JLabel("Jumlah"));
    formPanel.add(transaksiJumlahField);

    JPanel actionPanel = new JPanel();
    JButton tambahItemButton = new JButton("Tambah Item");
    JButton hapusItemButton = new JButton("Hapus Item");
    JButton clearItemButton = new JButton("Clear Item");
    JButton simpanTransaksiButton = new JButton("Simpan Transaksi");
    JButton refreshButton = new JButton("Refresh");

    tambahItemButton.addActionListener(event -> handleTambahItemTransaksi());
    hapusItemButton.addActionListener(event -> handleHapusItemTransaksi());
    clearItemButton.addActionListener(event -> resetTransaksiForm());
    simpanTransaksiButton.addActionListener(event -> handleSimpanTransaksi());
    refreshButton.addActionListener(event -> refreshTransaksiState());

    actionPanel.add(tambahItemButton);
    actionPanel.add(hapusItemButton);
    actionPanel.add(clearItemButton);
    actionPanel.add(simpanTransaksiButton);
    actionPanel.add(refreshButton);

    JScrollPane keranjangScrollPane = new JScrollPane(transaksiKeranjangTable);
    keranjangScrollPane.setBorder(BorderFactory.createTitledBorder("Keranjang Transaksi"));
    keranjangScrollPane.setPreferredSize(new Dimension(0, 120));

    JPanel keranjangPanel = new JPanel(new BorderLayout(8, 8));
    keranjangPanel.add(keranjangScrollPane, BorderLayout.CENTER);
    keranjangPanel.add(transaksiTotalLabel, BorderLayout.SOUTH);

    wrapperPanel.add(formPanel, BorderLayout.NORTH);
    wrapperPanel.add(actionPanel, BorderLayout.CENTER);
    wrapperPanel.add(keranjangPanel, BorderLayout.SOUTH);
    return wrapperPanel;
  }

  private JPanel buildFormPanel(String[] labels, JComponent[] fields, Runnable simpanAction, Runnable updateAction,
      Runnable deleteAction, Runnable refreshAction, Runnable clearAction) {
    JPanel wrapperPanel = new JPanel(new BorderLayout(8, 8));
    JPanel formPanel = new JPanel(new GridLayout(labels.length, 2, 8, 8));

    for (int index = 0; index < labels.length; index++) {
      formPanel.add(new JLabel(labels[index]));
      formPanel.add(fields[index]);
    }

    JPanel actionPanel = new JPanel();
    JButton simpanButton = new JButton("Simpan");
    JButton updateButton = new JButton("Update");
    JButton deleteButton = new JButton("Hapus");
    JButton refreshButton = new JButton("Refresh");
    JButton clearButton = new JButton("Clear");

    simpanButton.addActionListener(event -> simpanAction.run());
    refreshButton.addActionListener(event -> refreshAction.run());

    actionPanel.add(simpanButton);

    if (updateAction != null) {
      updateButton.addActionListener(event -> updateAction.run());
      actionPanel.add(updateButton);
    }

    if (deleteAction != null) {
      deleteButton.addActionListener(event -> deleteAction.run());
      actionPanel.add(deleteButton);
    }

    if (clearAction != null) {
      clearButton.addActionListener(event -> clearAction.run());
      actionPanel.add(clearButton);
    }

    actionPanel.add(refreshButton);

    wrapperPanel.add(formPanel, BorderLayout.CENTER);
    wrapperPanel.add(actionPanel, BorderLayout.SOUTH);
    return wrapperPanel;
  }

  private void handleSimpanKonsumen() {
    try {
      Konsumen konsumen = new Konsumen();
      konsumen.setNamaKonsumen(konsumenNamaField.getText());
      konsumen.setAlamat(konsumenAlamatField.getText());
      konsumen.setNoTelp(konsumenTeleponField.getText());
      konsumenService.tambahKonsumen(konsumen);
      resetKonsumenForm();
      refreshKonsumenState();
      showInfo("Data konsumen berhasil disimpan.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleUpdateKonsumen() {
    try {
      if (selectedKonsumenId == null) {
        throw new IllegalArgumentException("Pilih data konsumen yang akan diupdate.");
      }

      Konsumen konsumen = new Konsumen();
      konsumen.setIdKonsumen(selectedKonsumenId);
      konsumen.setNamaKonsumen(konsumenNamaField.getText());
      konsumen.setAlamat(konsumenAlamatField.getText());
      konsumen.setNoTelp(konsumenTeleponField.getText());
      konsumenService.updateKonsumen(konsumen);
      resetKonsumenForm();
      refreshKonsumenState();
      showInfo("Data konsumen berhasil diupdate.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleDeleteKonsumen() {
    try {
      if (selectedKonsumenId == null) {
        throw new IllegalArgumentException("Pilih data konsumen yang akan dihapus.");
      }

      konsumenService.deleteKonsumen(selectedKonsumenId);
      resetKonsumenForm();
      refreshKonsumenState();
      showInfo("Data konsumen berhasil dihapus.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleSimpanDistributor() {
    try {
      Distributor distributor = new Distributor();
      distributor.setNamaDistributor(distributorNamaField.getText());
      distributor.setAlamat(distributorAlamatField.getText());
      distributor.setNoTelp(distributorTeleponField.getText());
      distributorService.tambahDistributor(distributor);
      resetDistributorForm();
      refreshDistributorState();
      showInfo("Data distributor berhasil disimpan.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleUpdateDistributor() {
    try {
      if (selectedDistributorId == null) {
        throw new IllegalArgumentException("Pilih data distributor yang akan diupdate.");
      }

      Distributor distributor = new Distributor();
      distributor.setIdDistributor(selectedDistributorId);
      distributor.setNamaDistributor(distributorNamaField.getText());
      distributor.setAlamat(distributorAlamatField.getText());
      distributor.setNoTelp(distributorTeleponField.getText());
      distributorService.updateDistributor(distributor);
      resetDistributorForm();
      refreshDistributorState();
      showInfo("Data distributor berhasil diupdate.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleDeleteDistributor() {
    try {
      if (selectedDistributorId == null) {
        throw new IllegalArgumentException("Pilih data distributor yang akan dihapus.");
      }

      distributorService.deleteDistributor(selectedDistributorId);
      resetDistributorForm();
      refreshDistributorState();
      showInfo("Data distributor berhasil dihapus.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleSimpanBarang() {
    try {
      DistributorOption selectedDistributor = (DistributorOption) barangDistributorComboBox.getSelectedItem();

      if (selectedDistributor == null) {
        throw new IllegalArgumentException("Silakan pilih distributor terlebih dahulu.");
      }

      Barang barang = new Barang();
      barang.setNamaBarang(barangNamaField.getText());
      barang.setHarga(parseDecimal(barangHargaField));
      barang.setStok(Integer.parseInt(barangStokField.getText().trim()));
      barang.setIdDistributor(selectedDistributor.getIdDistributor());
      barangService.tambahBarang(barang);
      resetBarangForm();
      refreshBarangState();
      showInfo("Data barang berhasil disimpan.");
    } catch (NumberFormatException exception) {
      showError(new IllegalArgumentException("Harga dan stok harus berupa angka."));
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleUpdateBarang() {
    try {
      if (selectedBarangId == null) {
        throw new IllegalArgumentException("Pilih data barang yang akan diupdate.");
      }

      DistributorOption selectedDistributor = (DistributorOption) barangDistributorComboBox.getSelectedItem();

      if (selectedDistributor == null) {
        throw new IllegalArgumentException("Silakan pilih distributor terlebih dahulu.");
      }

      Barang barang = new Barang();
      barang.setIdBarang(selectedBarangId);
      barang.setNamaBarang(barangNamaField.getText());
      barang.setHarga(parseDecimal(barangHargaField));
      barang.setStok(Integer.parseInt(barangStokField.getText().trim()));
      barang.setIdDistributor(selectedDistributor.getIdDistributor());
      barangService.updateBarang(barang);
      resetBarangForm();
      refreshBarangState();
      showInfo("Data barang berhasil diupdate.");
    } catch (NumberFormatException exception) {
      showError(new IllegalArgumentException("Harga dan stok harus berupa angka."));
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleDeleteBarang() {
    try {
      if (selectedBarangId == null) {
        throw new IllegalArgumentException("Pilih data barang yang akan dihapus.");
      }

      barangService.deleteBarang(selectedBarangId);
      resetBarangForm();
      refreshBarangState();
      showInfo("Data barang berhasil dihapus.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleTambahItemTransaksi() {
    try {
      BarangOption selectedBarang = (BarangOption) transaksiBarangComboBox.getSelectedItem();

      if (selectedBarang == null) {
        throw new IllegalArgumentException("Silakan pilih barang terlebih dahulu.");
      }

      int jumlah = Integer.parseInt(transaksiJumlahField.getText().trim());

      if (jumlah <= 0) {
        throw new IllegalArgumentException("Jumlah barang harus lebih besar dari 0.");
      }

      Barang barang = barangService.getBarangById(selectedBarang.getIdBarang());
      if (barang == null) {
        throw new IllegalArgumentException("Barang tidak ditemukan.");
      }

      mergeOrAddKeranjangItem(barang, jumlah);
      resetTransaksiItemInput();
    } catch (NumberFormatException exception) {
      showError(new IllegalArgumentException("Jumlah harus berupa angka."));
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void handleHapusItemTransaksi() {
    int selectedRow = transaksiKeranjangTable.getSelectedRow();

    if (selectedRow < 0) {
      showError(new IllegalArgumentException("Pilih item keranjang yang akan dihapus."));
      return;
    }

    transaksiKeranjangTableModel.removeRow(selectedRow);
    updateTransaksiTotalLabel();
  }

  private void handleSimpanTransaksi() {
    try {
      KonsumenOption selectedKonsumen = (KonsumenOption) transaksiKonsumenComboBox.getSelectedItem();

      if (selectedKonsumen == null) {
        throw new IllegalArgumentException("Silakan pilih konsumen terlebih dahulu.");
      }

      if (transaksiKeranjangTableModel.getRowCount() == 0) {
        throw new IllegalArgumentException("Tambahkan minimal satu barang ke keranjang transaksi.");
      }

      transaksiPenjualanService.tambahTransaksiDenganDetail(
          selectedKonsumen.getIdKonsumen(),
          buildTransaksiDetailItems());
      resetTransaksiForm();
      refreshTransaksiState();
      showInfo("Data transaksi berhasil disimpan.");
    } catch (SQLException | IllegalArgumentException exception) {
      showError(exception);
    }
  }

  private void loadAllData() {
    loadDistributorOptions();
    loadKonsumenOptions();
    loadBarangOptions();
    loadKonsumenData();
    loadDistributorData();
    loadBarangData();
    loadTransaksiData();
  }

  private void loadKonsumenData() {
    try {
      konsumenTableModel.setRowCount(0);
      List<Konsumen> konsumenList = konsumenService.getAllKonsumen();
      for (Konsumen konsumen : konsumenList) {
        konsumenTableModel.addRow(new Object[] {
            konsumen.getIdKonsumen(),
            konsumen.getNamaKonsumen(),
            konsumen.getAlamat(),
            konsumen.getNoTelp() });
      }
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void loadDistributorData() {
    try {
      distributorTableModel.setRowCount(0);
      List<Distributor> distributorList = distributorService.getAllDistributor();
      for (Distributor distributor : distributorList) {
        distributorTableModel.addRow(new Object[] {
            distributor.getIdDistributor(),
            distributor.getNamaDistributor(),
            distributor.getAlamat(),
            distributor.getNoTelp() });
      }
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void loadDistributorOptions() {
    try {
      barangDistributorComboBox.removeAllItems();
      List<Distributor> distributorList = distributorService.getAllDistributor();
      for (Distributor distributor : distributorList) {
        barangDistributorComboBox.addItem(new DistributorOption(
            distributor.getIdDistributor(),
            distributor.getNamaDistributor()));
      }
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void loadKonsumenOptions() {
    try {
      transaksiKonsumenComboBox.removeAllItems();
      List<Konsumen> konsumenList = konsumenService.getAllKonsumen();
      for (Konsumen konsumen : konsumenList) {
        transaksiKonsumenComboBox.addItem(new KonsumenOption(
            konsumen.getIdKonsumen(),
            konsumen.getNamaKonsumen()));
      }
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void loadBarangOptions() {
    try {
      transaksiBarangComboBox.removeAllItems();
      List<Barang> barangList = barangService.getAllBarang();
      for (Barang barang : barangList) {
        transaksiBarangComboBox.addItem(new BarangOption(
            barang.getIdBarang(),
            barang.getNamaBarang(),
            barang.getStok()));
      }
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void loadBarangData() {
    try {
      barangTableModel.setRowCount(0);
      List<Barang> barangList = barangService.getAllBarang();
      for (Barang barang : barangList) {
        String namaDistributor = findDistributorName(barang.getIdDistributor());
        barangTableModel.addRow(new Object[] {
            barang.getIdBarang(),
            barang.getNamaBarang(),
            barang.getHarga(),
            barang.getStok(),
            namaDistributor });
      }
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void loadTransaksiData() {
    try {
      transaksiTableModel.setRowCount(0);
      List<TransaksiPenjualan> transaksiList = transaksiPenjualanService.getAllTransaksi();
      for (TransaksiPenjualan transaksi : transaksiList) {
        transaksiTableModel.addRow(new Object[] {
            transaksi.getIdTransaksi(),
            transaksi.getTanggalTransaksi(),
            defaultDisplayValue(transaksi.getNamaKonsumen()),
            transaksi.getTotalHarga() });
      }

      clearTransaksiDetailData();
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void loadSelectedTransaksiDetail() {
    int selectedRow = transaksiTable.getSelectedRow();

    if (selectedRow < 0) {
      clearTransaksiDetailData();
      return;
    }

    int idTransaksi = Integer.parseInt(transaksiTableModel.getValueAt(selectedRow, 0).toString());
    loadTransaksiDetailData(idTransaksi);
  }

  private void loadTransaksiDetailData(int idTransaksi) {
    try {
      transaksiDetailTableModel.setRowCount(0);
      List<DetailTransaksi> detailList = detailTransaksiService.getDetailByTransaksiId(idTransaksi);
      for (DetailTransaksi detail : detailList) {
        Barang barang = barangService.getBarangById(detail.getIdBarang());
        String namaBarang = barang == null ? "-" : defaultDisplayValue(barang.getNamaBarang());
        String namaDistributor = findDistributorNameByBarang(barang);

        transaksiDetailTableModel.addRow(new Object[] {
            detail.getIdDetail(),
            namaBarang,
            namaDistributor,
            detail.getJumlah(),
            detail.getHargaSatuan(),
            detail.getSubtotal() });
      }
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void populateKonsumenForm() {
    int selectedRow = konsumenTable.getSelectedRow();

    if (selectedRow < 0) {
      return;
    }

    selectedKonsumenId = Integer.parseInt(konsumenTableModel.getValueAt(selectedRow, 0).toString());
    konsumenNamaField.setText(valueAsString(konsumenTableModel.getValueAt(selectedRow, 1)));
    konsumenAlamatField.setText(valueAsString(konsumenTableModel.getValueAt(selectedRow, 2)));
    konsumenTeleponField.setText(valueAsString(konsumenTableModel.getValueAt(selectedRow, 3)));
  }

  private void populateDistributorForm() {
    int selectedRow = distributorTable.getSelectedRow();

    if (selectedRow < 0) {
      return;
    }

    selectedDistributorId = Integer.parseInt(distributorTableModel.getValueAt(selectedRow, 0).toString());
    distributorNamaField.setText(valueAsString(distributorTableModel.getValueAt(selectedRow, 1)));
    distributorAlamatField.setText(valueAsString(distributorTableModel.getValueAt(selectedRow, 2)));
    distributorTeleponField.setText(valueAsString(distributorTableModel.getValueAt(selectedRow, 3)));
  }

  private void populateBarangForm() {
    int selectedRow = barangTable.getSelectedRow();

    if (selectedRow < 0) {
      return;
    }

    selectedBarangId = Integer.parseInt(barangTableModel.getValueAt(selectedRow, 0).toString());
    barangNamaField.setText(valueAsString(barangTableModel.getValueAt(selectedRow, 1)));
    barangHargaField.setText(valueAsString(barangTableModel.getValueAt(selectedRow, 2)));
    barangStokField.setText(valueAsString(barangTableModel.getValueAt(selectedRow, 3)));

    try {
      Barang barang = barangService.getBarangById(selectedBarangId);
      selectDistributorOption(barang.getIdDistributor());
    } catch (SQLException exception) {
      showError(exception);
    }
  }

  private void configureSelection(JTable table, ListSelectionListener listener) {
    table.getSelectionModel().addListSelectionListener(event -> {
      if (!event.getValueIsAdjusting()) {
        listener.valueChanged(event);
      }
    });
  }

  private void selectDistributorOption(int idDistributor) {
    for (int index = 0; index < barangDistributorComboBox.getItemCount(); index++) {
      DistributorOption option = barangDistributorComboBox.getItemAt(index);
      if (option.getIdDistributor() == idDistributor) {
        barangDistributorComboBox.setSelectedIndex(index);
        break;
      }
    }
  }

  private void refreshKonsumenState() {
    loadKonsumenData();
    loadKonsumenOptions();
  }

  private void refreshDistributorState() {
    loadDistributorData();
    loadDistributorOptions();
    loadBarangData();
  }

  private void refreshBarangState() {
    loadBarangData();
    loadBarangOptions();
  }

  private void refreshTransaksiState() {
    loadTransaksiData();
    loadBarangData();
    loadBarangOptions();
    clearTransaksiKeranjang();
    transaksiTable.clearSelection();
  }

  private void resetKonsumenForm() {
    clearFields(konsumenNamaField, konsumenAlamatField, konsumenTeleponField);
    selectedKonsumenId = null;
    konsumenTable.clearSelection();
  }

  private void resetDistributorForm() {
    clearFields(distributorNamaField, distributorAlamatField, distributorTeleponField);
    selectedDistributorId = null;
    distributorTable.clearSelection();
  }

  private void resetBarangForm() {
    clearFields(barangNamaField, barangHargaField, barangStokField);
    selectedBarangId = null;
    barangTable.clearSelection();
    if (barangDistributorComboBox.getItemCount() > 0) {
      barangDistributorComboBox.setSelectedIndex(0);
    }
  }

  private void resetTransaksiForm() {
    clearTransaksiKeranjang();
    resetTransaksiItemInput();
    if (transaksiKonsumenComboBox.getItemCount() > 0) {
      transaksiKonsumenComboBox.setSelectedIndex(0);
    }
  }

  private void resetTransaksiItemInput() {
    clearFields(transaksiJumlahField);
    if (transaksiBarangComboBox.getItemCount() > 0) {
      transaksiBarangComboBox.setSelectedIndex(0);
    }
  }

  private void mergeOrAddKeranjangItem(Barang barang, int jumlahTambahan) {
    for (int index = 0; index < transaksiKeranjangTableModel.getRowCount(); index++) {
      int idBarang = Integer.parseInt(transaksiKeranjangTableModel.getValueAt(index, 0).toString());
      if (idBarang == barang.getIdBarang()) {
        int jumlahSaatIni = Integer.parseInt(transaksiKeranjangTableModel.getValueAt(index, 3).toString());
        int jumlahBaru = jumlahSaatIni + jumlahTambahan;

        if (jumlahBaru > barang.getStok()) {
          throw new IllegalArgumentException("Jumlah barang melebihi stok tersedia.");
        }

        transaksiKeranjangTableModel.setValueAt(jumlahBaru, index, 3);
        transaksiKeranjangTableModel.setValueAt(calculateSubtotal(barang.getHarga(), jumlahBaru), index, 5);
        updateTransaksiTotalLabel();
        return;
      }
    }

    if (jumlahTambahan > barang.getStok()) {
      throw new IllegalArgumentException("Jumlah barang melebihi stok tersedia.");
    }

    transaksiKeranjangTableModel.addRow(new Object[] {
        barang.getIdBarang(),
        barang.getNamaBarang(),
        findDistributorNameByBarang(barang),
        jumlahTambahan,
        barang.getHarga(),
        calculateSubtotal(barang.getHarga(), jumlahTambahan) });
    updateTransaksiTotalLabel();
  }

  private List<DetailTransaksi> buildTransaksiDetailItems() {
    List<DetailTransaksi> detailItems = new ArrayList<>();

    for (int index = 0; index < transaksiKeranjangTableModel.getRowCount(); index++) {
      DetailTransaksi detail = new DetailTransaksi();
      detail.setIdBarang(Integer.parseInt(transaksiKeranjangTableModel.getValueAt(index, 0).toString()));
      detail.setJumlah(Integer.parseInt(transaksiKeranjangTableModel.getValueAt(index, 3).toString()));
      detailItems.add(detail);
    }

    return detailItems;
  }

  private String findDistributorName(int idDistributor) {
    for (int index = 0; index < barangDistributorComboBox.getItemCount(); index++) {
      DistributorOption option = barangDistributorComboBox.getItemAt(index);
      if (option.getIdDistributor() == idDistributor) {
        return option.toString();
      }
    }

    return String.valueOf(idDistributor);
  }

  private String findDistributorNameByBarang(Barang barang) {
    if (barang == null) {
      return "-";
    }

    try {
      Distributor distributor = distributorService.getDistributorById(barang.getIdDistributor());
      if (distributor == null) {
        return String.valueOf(barang.getIdDistributor());
      }

      return defaultDisplayValue(distributor.getNamaDistributor());
    } catch (SQLException exception) {
      showError(exception);
      return String.valueOf(barang.getIdDistributor());
    }
  }

  private BigDecimal parseDecimal(JTextField field) {
    return new java.math.BigDecimal(field.getText().trim());
  }

  private BigDecimal calculateSubtotal(BigDecimal harga, int jumlah) {
    return harga.multiply(BigDecimal.valueOf(jumlah));
  }

  private String valueAsString(Object value) {
    return value == null ? "" : value.toString();
  }

  private String defaultDisplayValue(String value) {
    return value == null || value.isBlank() ? "-" : value;
  }

  private void clearFields(JTextField... fields) {
    for (JTextField field : fields) {
      field.setText("");
    }
  }

  private void clearTransaksiDetailData() {
    transaksiDetailTableModel.setRowCount(0);
  }

  private void clearTransaksiKeranjang() {
    transaksiKeranjangTableModel.setRowCount(0);
    transaksiKeranjangTable.clearSelection();
    updateTransaksiTotalLabel();
  }

  private void updateTransaksiTotalLabel() {
    BigDecimal total = BigDecimal.ZERO;

    for (int index = 0; index < transaksiKeranjangTableModel.getRowCount(); index++) {
      Object subtotal = transaksiKeranjangTableModel.getValueAt(index, 5);
      if (subtotal instanceof BigDecimal) {
        total = total.add((BigDecimal) subtotal);
      } else if (subtotal != null) {
        total = total.add(new BigDecimal(subtotal.toString()));
      }
    }

    transaksiTotalLabel.setText("Total Keranjang: Rp " + total);
  }

  private void showInfo(String message) {
    JOptionPane.showMessageDialog(this, message, "Informasi", JOptionPane.INFORMATION_MESSAGE);
  }

  private void showError(Exception exception) {
    JOptionPane.showMessageDialog(this, exception.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
  }

  private static class DistributorOption {

    private final int idDistributor;
    private final String namaDistributor;

    private DistributorOption(int idDistributor, String namaDistributor) {
      this.idDistributor = idDistributor;
      this.namaDistributor = namaDistributor;
    }

    private int getIdDistributor() {
      return idDistributor;
    }

    @Override
    public String toString() {
      return idDistributor + " - " + namaDistributor;
    }
  }

  private static class KonsumenOption {

    private final int idKonsumen;
    private final String namaKonsumen;

    private KonsumenOption(int idKonsumen, String namaKonsumen) {
      this.idKonsumen = idKonsumen;
      this.namaKonsumen = namaKonsumen;
    }

    private int getIdKonsumen() {
      return idKonsumen;
    }

    @Override
    public String toString() {
      return idKonsumen + " - " + namaKonsumen;
    }
  }

  private static class BarangOption {

    private final int idBarang;
    private final String namaBarang;
    private final int stok;

    private BarangOption(int idBarang, String namaBarang, int stok) {
      this.idBarang = idBarang;
      this.namaBarang = namaBarang;
      this.stok = stok;
    }

    private int getIdBarang() {
      return idBarang;
    }

    @Override
    public String toString() {
      return idBarang + " - " + namaBarang + " (stok: " + stok + ")";
    }
  }
}