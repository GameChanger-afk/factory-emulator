package factory.gui;

import factory.dealers.Dealer;
import factory.parts.Body;
import factory.parts.Motor;
import factory.parts.Accessory;
import factory.parts.Car;
import factory.storage.Storage;
import factory.suppliers.BodySupplier;
import factory.suppliers.MotorSupplier;
import factory.suppliers.AccessorySupplier;
import factory.workers.AssembleCarTask;
import threadpool.ThreadPool;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FactoryGUI {
    private JFrame frame;
    private Storage<Body> bodyStorage;
    private Storage<Motor> motorStorage;
    private Storage<Accessory> accStorage;
    private Storage<Car> carStorage;
    private ThreadPool pool;
    private List<BodySupplier> bodySuppliers;
    private List<MotorSupplier> motorSuppliers;
    private List<AccessorySupplier> accSuppliers;
    private List<Dealer> dealers;
    
    private JLabel lblBody, lblMotor, lblAcc, lblCars, lblQueue, lblTotal;
    private JSlider sliderBody, sliderMotor, sliderAcc, sliderDealer;

    public FactoryGUI(Storage<Body> bodyStorage, Storage<Motor> motorStorage,
                      Storage<Accessory> accStorage, Storage<Car> carStorage,
                      ThreadPool pool, List<BodySupplier> bodySuppliers,
                      List<MotorSupplier> motorSuppliers, List<AccessorySupplier> accSuppliers,
                      List<Dealer> dealers) {
        this.bodyStorage = bodyStorage;
        this.motorStorage = motorStorage;
        this.accStorage = accStorage;
        this.carStorage = carStorage;
        this.pool = pool;
        this.bodySuppliers = bodySuppliers;
        this.motorSuppliers = motorSuppliers;
        this.accSuppliers = accSuppliers;
        this.dealers = dealers;
        initUI();
    }

    private void initUI() {
        frame = new JFrame("Car Factory Simulator");
        frame.setSize(550, 550);
        frame.setLayout(new BorderLayout());
        
        JPanel statsPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Storage"));
        statsPanel.add(new JLabel("Bodies:")); lblBody = new JLabel("0"); statsPanel.add(lblBody);
        statsPanel.add(new JLabel("Motors:")); lblMotor = new JLabel("0"); statsPanel.add(lblMotor);
        statsPanel.add(new JLabel("Accessories:")); lblAcc = new JLabel("0"); statsPanel.add(lblAcc);
        statsPanel.add(new JLabel("Cars (Ready):")); lblCars = new JLabel("0"); statsPanel.add(lblCars);
        statsPanel.add(new JLabel("Total Produced:")); lblTotal = new JLabel("0"); statsPanel.add(lblTotal);
        statsPanel.add(new JLabel("Tasks in Queue:")); lblQueue = new JLabel("0"); statsPanel.add(lblQueue);
        frame.add(statsPanel, BorderLayout.SOUTH);
        
        JPanel controlPanel = new JPanel();
        controlPanel.setBorder(BorderFactory.createTitledBorder("Speed (ms)"));
        controlPanel.setLayout(new GridLayout(4, 1, 10, 10));
        
        JPanel bodyPanel = new JPanel(new BorderLayout());
        bodyPanel.add(new JLabel("Bodies:"), BorderLayout.WEST);
        sliderBody = createSlider("Bodies", 200); bodyPanel.add(sliderBody, BorderLayout.CENTER);
        
        JPanel motorPanel = new JPanel(new BorderLayout());
        motorPanel.add(new JLabel("Motors:"), BorderLayout.WEST);
        sliderMotor = createSlider("Motors", 200); motorPanel.add(sliderMotor, BorderLayout.CENTER);
        
        JPanel accPanel = new JPanel(new BorderLayout());
        accPanel.add(new JLabel("Accessories:"), BorderLayout.WEST);
        sliderAcc = createSlider("Accessories", 200); accPanel.add(sliderAcc, BorderLayout.CENTER);
        
        JPanel dealerPanel = new JPanel(new BorderLayout());
        dealerPanel.add(new JLabel("Dealers:"), BorderLayout.WEST);
        sliderDealer = createSlider("Dealers", 1000); dealerPanel.add(sliderDealer, BorderLayout.CENTER);
        
        controlPanel.add(bodyPanel); controlPanel.add(motorPanel);
        controlPanel.add(accPanel); controlPanel.add(dealerPanel);
        frame.add(controlPanel, BorderLayout.CENTER);
        
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                pool.stop();
                dealers.forEach(Dealer::stop);
                bodySuppliers.forEach(s -> s.stop());
                motorSuppliers.forEach(s -> s.stop());
                accSuppliers.forEach(s -> s.stop());
                try { Thread.sleep(500); } catch(Exception ex){}
                System.exit(0);
            }
        });
        
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> updateStats());
        timer.start();
        frame.setVisible(true);
    }

    private JSlider createSlider(String label, int initialValue) {
        JSlider slider = new JSlider(50, 2000, initialValue);
        slider.setPaintTicks(true); slider.setPaintLabels(true); slider.setMajorTickSpacing(500);
        slider.addChangeListener(e -> {
            if (!slider.getValueIsAdjusting()) {
                int val = slider.getValue();
                if (label.equals("Bodies")) bodySuppliers.forEach(s -> s.setDelay(val));
                if (label.equals("Motors")) motorSuppliers.forEach(s -> s.setDelay(val));
                if (label.equals("Accessories")) accSuppliers.forEach(s -> s.setDelay(val));
                if (label.equals("Dealers")) dealers.forEach(d -> d.setDelay(val));
            }
        });
        return slider;
    }

    private void updateStats() {
        lblBody.setText(String.valueOf(bodyStorage.size()));
        lblMotor.setText(String.valueOf(motorStorage.size()));
        lblAcc.setText(String.valueOf(accStorage.size()));
        lblCars.setText(String.valueOf(carStorage.size()));
        lblQueue.setText(String.valueOf(pool.getQueueSize()));
        lblTotal.setText(String.valueOf(AssembleCarTask.getTotalProduced()));
    }
}