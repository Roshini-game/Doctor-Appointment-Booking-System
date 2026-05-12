import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class AppointmentSystem {

    private Map<String, Doctor> doctors = new HashMap<>();
    private Map<String, List<Appointment>> patients = new HashMap<>();
    private List<Appointment> appointments = new ArrayList<>();
    private List<Feedback> feedbackList = new ArrayList<>();

    class Doctor {
        String name;
        double consultationFee;
        List<Appointment> appointments;

        Doctor(String name, double consultationFee) {
            this.name = name;
            this.consultationFee = consultationFee;
            this.appointments = new ArrayList<>();
        }
    }

    class Appointment {
        String doctorName, patientName, date;
        boolean confirmed, paid, urgent;

        Appointment(String doctorName, String patientName, String date, boolean urgent) {
            this.doctorName = doctorName;
            this.patientName = patientName;
            this.date = date;
            this.confirmed = false;
            this.paid = false;
            this.urgent = urgent;
        }
    }

    class Feedback {
        String user;
        String feedbackText;
        String sentiment;

        Feedback(String user, String feedbackText, String sentiment) {
            this.user = user;
            this.feedbackText = feedbackText;
            this.sentiment = sentiment;
        }
    }

    public static void main(String[] args) {
        new AppointmentSystem().createGUI();
    }

    public void createGUI() {

        JFrame frame = new JFrame("Doctor Appointment Booking System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);

        JPanel panel = new JPanel(new GridLayout(0, 1));

        String[] options = {
                "Register Doctor",
                "Register Patient",
                "Book Appointment",
                "Confirm Appointment",
                "Make Payment",
                "View Payment Status",
                "View Doctor Schedule",
                "View Patient Schedule",
                "Provide Feedback",
                "View Feedback",
                "Exit"
        };

        for (String option : options) {
            JButton button = new JButton(option);

            button.addActionListener(e -> handleAction(option));

            panel.add(button);
        }

        frame.add(panel);
        frame.setVisible(true);
    }

    private void handleAction(String action) {

        switch (action) {

            case "Register Doctor":
                registerDoctor();
                break;

            case "Register Patient":
                registerPatient();
                break;

            case "Book Appointment":
                bookAppointment();
                break;

            case "Confirm Appointment":
                confirmAppointment();
                break;

            case "Make Payment":
                makePayment();
                break;

            case "View Payment Status":
                viewPaymentStatus();
                break;

            case "View Doctor Schedule":
                viewDoctorSchedule();
                break;

            case "View Patient Schedule":
                viewPatientSchedule();
                break;

            case "Provide Feedback":
                provideFeedback();
                break;

            case "View Feedback":
                viewFeedback();
                break;

            case "Exit":
                System.exit(0);
                break;

            default:
                JOptionPane.showMessageDialog(null, "Invalid Option");
        }
    }

    private void registerDoctor() {

        String name = JOptionPane.showInputDialog("Enter Doctor Name:");

        if (name == null || name.isEmpty()) {
            return;
        }

        if (doctors.containsKey(name)) {
            JOptionPane.showMessageDialog(null, "Doctor Already Registered");
            return;
        }

        try {

            double fee = Double.parseDouble(
                    JOptionPane.showInputDialog("Enter Consultation Fee:")
            );

            doctors.put(name, new Doctor(name, fee));

            JOptionPane.showMessageDialog(null,
                    "Doctor Registered Successfully");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Invalid Fee Input");
        }
    }

    private void registerPatient() {

        String name = JOptionPane.showInputDialog("Enter Patient Name:");

        if (name == null || name.isEmpty()) {
            return;
        }

        if (patients.containsKey(name)) {

            JOptionPane.showMessageDialog(null,
                    "Patient Already Registered");

            return;
        }

        patients.put(name, new ArrayList<>());

        JOptionPane.showMessageDialog(null,
                "Patient Registered Successfully");
    }

    private void bookAppointment() {

        String doctorName = JOptionPane.showInputDialog("Enter Doctor Name:");
        String patientName = JOptionPane.showInputDialog("Enter Patient Name:");
        String date = JOptionPane.showInputDialog("Enter Appointment Date (YYYY-MM-DD):");
        String request = JOptionPane.showInputDialog("Describe Your Request:");

        boolean isUrgent = isUrgentRequest(request);

        if (!doctors.containsKey(doctorName) ||
                !patients.containsKey(patientName)) {

            JOptionPane.showMessageDialog(null,
                    "Doctor or Patient Not Found");

            return;
        }

        Appointment appointment = new Appointment(
                doctorName,
                patientName,
                date,
                isUrgent
        );

        appointments.add(appointment);

        doctors.get(doctorName).appointments.add(appointment);

        patients.get(patientName).add(appointment);

        JOptionPane.showMessageDialog(null,
                "Appointment Booked Successfully");
    }

    private void confirmAppointment() {

        String doctorName = JOptionPane.showInputDialog("Enter Doctor Name:");
        String patientName = JOptionPane.showInputDialog("Enter Patient Name:");
        String date = JOptionPane.showInputDialog("Enter Appointment Date:");

        for (Appointment appointment : appointments) {

            if (appointment.doctorName.equals(doctorName)
                    && appointment.patientName.equals(patientName)
                    && appointment.date.equals(date)) {

                appointment.confirmed = true;

                JOptionPane.showMessageDialog(null,
                        "Appointment Confirmed");

                return;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Appointment Not Found");
    }

    private void makePayment() {

        String doctorName = JOptionPane.showInputDialog("Enter Doctor Name:");
        String patientName = JOptionPane.showInputDialog("Enter Patient Name:");
        String date = JOptionPane.showInputDialog("Enter Appointment Date:");

        for (Appointment appointment : appointments) {

            if (appointment.doctorName.equals(doctorName)
                    && appointment.patientName.equals(patientName)
                    && appointment.date.equals(date)
                    && appointment.confirmed) {

                if (appointment.paid) {

                    JOptionPane.showMessageDialog(null,
                            "Payment Already Completed");

                } else {

                    appointment.paid = true;

                    JOptionPane.showMessageDialog(null,
                            "Payment Successful");
                }

                return;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Appointment Not Confirmed or Not Found");
    }

    private void viewPaymentStatus() {

        String doctorName = JOptionPane.showInputDialog("Enter Doctor Name:");
        String patientName = JOptionPane.showInputDialog("Enter Patient Name:");
        String date = JOptionPane.showInputDialog("Enter Appointment Date:");

        for (Appointment appointment : appointments) {

            if (appointment.doctorName.equals(doctorName)
                    && appointment.patientName.equals(patientName)
                    && appointment.date.equals(date)) {

                String status = appointment.paid ? "Paid" : "Pending";

                JOptionPane.showMessageDialog(null,
                        "Payment Status : " + status);

                return;
            }
        }

        JOptionPane.showMessageDialog(null,
                "Appointment Not Found");
    }

    private void viewDoctorSchedule() {

        String doctorName = JOptionPane.showInputDialog("Enter Doctor Name:");

        if (!doctors.containsKey(doctorName)) {

            JOptionPane.showMessageDialog(null,
                    "Doctor Not Found");

            return;
        }

        StringBuilder schedule = new StringBuilder();

        schedule.append("Doctor Schedule\n\n");

        for (Appointment appointment : doctors.get(doctorName).appointments) {

            schedule.append("Patient : ")
                    .append(appointment.patientName)
                    .append("\nDate : ")
                    .append(appointment.date)
                    .append("\nConfirmed : ")
                    .append(appointment.confirmed ? "Yes" : "No")
                    .append("\nPaid : ")
                    .append(appointment.paid ? "Yes" : "No")
                    .append("\nUrgency : ")
                    .append(appointment.urgent ? "Urgent" : "Normal")
                    .append("\n\n");
        }

        JOptionPane.showMessageDialog(null,
                schedule.toString());
    }

    private void viewPatientSchedule() {

        String patientName = JOptionPane.showInputDialog("Enter Patient Name:");

        if (!patients.containsKey(patientName)) {

            JOptionPane.showMessageDialog(null,
                    "Patient Not Found");

            return;
        }

        StringBuilder schedule = new StringBuilder();

        schedule.append("Patient Appointments\n\n");

        for (Appointment appointment : patients.get(patientName)) {

            schedule.append("Doctor : ")
                    .append(appointment.doctorName)
                    .append("\nDate : ")
                    .append(appointment.date)
                    .append("\nConfirmed : ")
                    .append(appointment.confirmed ? "Yes" : "No")
                    .append("\nPaid : ")
                    .append(appointment.paid ? "Yes" : "No")
                    .append("\nUrgency : ")
                    .append(appointment.urgent ? "Urgent" : "Normal")
                    .append("\n\n");
        }

        JOptionPane.showMessageDialog(null,
                schedule.toString());
    }

    private void provideFeedback() {

        String user = JOptionPane.showInputDialog("Enter Your Name:");

        String feedbackText = JOptionPane.showInputDialog(
                "Provide Your Feedback:"
        );

        String sentiment = analyzeSentiment(feedbackText);

        Feedback feedback = new Feedback(
                user,
                feedbackText,
                sentiment
        );

        feedbackList.add(feedback);

        JOptionPane.showMessageDialog(null,
                "Feedback Submitted\nSentiment : " + sentiment);
    }

    private void viewFeedback() {

        if (feedbackList.isEmpty()) {

            JOptionPane.showMessageDialog(null,
                    "No Feedback Available");

            return;
        }

        StringBuilder allFeedback = new StringBuilder();

        allFeedback.append("Feedback List\n\n");

        for (Feedback feedback : feedbackList) {

            allFeedback.append(feedback.user)
                    .append(" : ")
                    .append(feedback.feedbackText)
                    .append("\nSentiment : ")
                    .append(feedback.sentiment)
                    .append("\n\n");
        }

        JOptionPane.showMessageDialog(null,
                allFeedback.toString());
    }

    private boolean isUrgentRequest(String requestText) {

        String[] urgentKeywords = {
                "urgent",
                "immediate",
                "emergency",
                "asap",
                "as soon as possible"
        };

        for (String keyword : urgentKeywords) {

            if (requestText.toLowerCase().contains(keyword.toLowerCase())) {

                return true;
            }
        }

        return false;
    }

    private String analyzeSentiment(String text) {

        text = text.toLowerCase();

        if (text.contains("good")
                || text.contains("excellent")
                || text.contains("great")
                || text.contains("nice")) {

            return "Positive";

        } else if (text.contains("bad")
                || text.contains("terrible")
                || text.contains("poor")) {

            return "Negative";

        } else {

            return "Neutral";
        }
    }
}