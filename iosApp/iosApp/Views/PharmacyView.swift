import SwiftUI
import shared

struct PharmacyView: View {
    @ObservedObject var viewModel: DashboardViewModel
    @State private var showAddSheet = false

    var body: some View {
        List {
            if viewModel.prescriptions.isEmpty {
                Text("No active medicines logged.")
                    .foregroundColor(.gray)
            } else {
                ForEach(viewModel.prescriptions, id: \.id) { med in
                    HStack {
                        VStack(alignment: .leading) {
                            Text(med.medicineName).font(.headline)
                            Text("\(med.dosage ?? "") - \(med.frequency ?? "")")
                                .font(.subheadline)
                            if let reminder = med.reminderTime {
                                Text("Reminder: \(reminder)")
                                    .font(.caption)
                                    .foregroundColor(.blue)
                            }
                        }
                        Spacer()
                        Button(action: {
                            viewModel.deletePrescription(id: med.id)
                        }) {
                            Image(systemName: "trash")
                                .foregroundColor(.red)
                        }
                    }
                }
            }
        }
        .navigationTitle("Pharmacy")
        .toolbar {
            ToolbarItem(placement: .navigationBarTrailing) {
                Button(action: { showAddSheet = true }) {
                    Image(systemName: "plus")
                }
            }
        }
        .sheet(isPresented: $showAddSheet) {
            AddPrescriptionView(viewModel: viewModel)
        }
    }
}

struct AddPrescriptionView: View {
    @ObservedObject var viewModel: DashboardViewModel
    @Environment(\.presentationMode) var presentationMode

    @State private var name = ""
    @State private var dosage = ""
    @State private var frequency = ""
    @State private var reminderTime = ""

    var body: some View {
        NavigationView {
            Form {
                TextField("Medicine Name", text: $name)
                TextField("Dosage", text: $dosage)
                TextField("Frequency", text: $frequency)
                TextField("Reminder (HH:mm)", text: $reminderTime)

                Button("Add Medication") {
                    viewModel.addPrescription(
                        name: name,
                        dosage: dosage,
                        frequency: frequency,
                        doses: 30,
                        prescribedBy: "General Practitioner",
                        reminderTime: reminderTime.isEmpty ? nil : reminderTime
                    )
                    presentationMode.wrappedValue.dismiss()
                }
                .disabled(name.isEmpty)
            }
            .navigationTitle("Add Medicine")
            .toolbar {
                ToolbarItem(placement: .navigationBarLeading) {
                    Button("Cancel") {
                        presentationMode.wrappedValue.dismiss()
                    }
                }
            }
        }
    }
}
