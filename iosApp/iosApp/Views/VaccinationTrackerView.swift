import SwiftUI
import shared

struct VaccinationTrackerView: View {
    @ObservedObject var viewModel: DashboardViewModel
    @Environment(\.presentationMode) var presentationMode

    var body: some View {
        List {
            ForEach(viewModel.vaccinations, id: \.id) { vaccine in
                HStack {
                    VStack(alignment: .leading) {
                        Text(vaccine.vaccineName)
                            .font(.headline)
                        if let notes = vaccine.notes {
                            Text(notes).font(.subheadline).foregroundColor(.gray)
                        }
                        if vaccine.status == "COMPLETED" {
                            Text("Done on: \(vaccine.administeredDate ?? "")")
                                .font(.caption)
                                .foregroundColor(.green)
                        } else {
                            Text("Due: \(vaccine.dueDate)")
                                .font(.caption)
                                .foregroundColor(.red)
                        }
                    }

                    Spacer()

                    if vaccine.status != "COMPLETED" {
                        Button("Done") {
                            viewModel.markVaccinationDone(id: vaccine.id, date: "2024-05-15")
                        }
                        .buttonStyle(.borderedProminent)
                    } else {
                        Image(systemName: "checkmark.circle.fill")
                            .foregroundColor(.green)
                    }
                }
            }
        }
        .navigationTitle("Vaccinations")
    }
}
