import Foundation
import shared
import Combine

@MainActor
class DashboardViewModel: ObservableObject {
    let sdk: Glow9SDK

    @Published var userProfile: UserProfile? = nil
    @Published var symptoms: [SymptomLog] = []
    @Published var kicks: [KickLog] = []
    @Published var contractions: [ContractionLog] = []
    @Published var vaccinations: [VaccinationLog] = []
    @Published var prescriptions: [PrescriptionLog] = []
    @Published var healthFacilities: [HealthFacility] = []

    init(sdk: Glow9SDK) {
        self.sdk = sdk
        loadData()
    }

    func loadData() {
        Task {
            do {
                self.userProfile = try await sdk.repository.getUser()
                self.symptoms = try await sdk.repository.getSymptoms()
                self.kicks = try await sdk.repository.getRecentKicks()
                self.contractions = try await sdk.repository.getContractions()
                self.vaccinations = try await sdk.repository.getVaccinations()
                self.prescriptions = try await sdk.repository.getActivePrescriptions()
                self.healthFacilities = sdk.repository.getHealthFacilities()
            } catch {
                print("Error loading data: \(error)")
            }
        }
    }

    func logSymptom(name: String, intensity: Int64, notes: String?) {
        Task {
            try? await sdk.repository.logSymptom(name: name, intensity: intensity, notes: notes)
            loadData()
        }
    }

    func startKickSession() {
        Task {
            try? await sdk.repository.startKickSession()
            loadData()
        }
    }

    func recordKick() {
        Task {
            try? await sdk.repository.recordKick()
            loadData()
        }
    }

    func logContraction(startTime: Int64, endTime: Int64, interval: Int64?) {
        Task {
            try? await sdk.repository.logContraction(startTime: startTime, endTime: endTime, interval: interval != nil ? KotlinLong(value: interval!) : nil)
            loadData()
        }
    }

    func markVaccinationDone(id: Int64, date: String) {
        Task {
            try? await sdk.repository.updateVaccinationStatus(id: id, status: "COMPLETED", administeredDate: date)
            loadData()
        }
    }

    func addPrescription(name: String, dosage: String?, frequency: String?, doses: Int64?, prescribedBy: String?, reminderTime: String?) {
        Task {
            try? await sdk.repository.addPrescription(name: name, dosage: dosage, frequency: frequency, doses: doses != nil ? KotlinLong(value: doses!) : nil, prescribedBy: prescribedBy, imageUrl: nil, reminderTime: reminderTime)
            loadData()
        }
    }

    func deletePrescription(id: Int64) {
        Task {
            try? await sdk.repository.deletePrescription(id: id)
            loadData()
        }
    }
}
