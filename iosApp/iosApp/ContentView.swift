import SwiftUI
import shared

struct ContentView: View {
    let sdk: Glow9SDK
    @StateObject var viewModel: DashboardViewModel

    init(sdk: Glow9SDK) {
        self.sdk = sdk
        _viewModel = StateObject(wrappedValue: DashboardViewModel(sdk: sdk))
    }

    var body: some View {
        NavigationView {
            List {
                Section(header: Text("User Profile")) {
                    if let user = viewModel.userProfile {
                        VStack(alignment: .leading) {
                            Text(user.fullName).font(.headline)
                            Text("Tier: \(user.tier.name)").font(.subheadline)
                            if let provider = user.medicalAidProvider {
                                Text("Medical Aid: \(provider)").font(.caption)
                            }
                        }
                    } else {
                        Text("Loading profile...")
                    }
                }

                Section(header: Text("Trackers")) {
                    NavigationLink(destination: KickCounterView(viewModel: viewModel)) {
                        Label("Kick Counter", systemImage: "figure.walk")
                    }
                    NavigationLink(destination: ContractionTimerView(viewModel: viewModel)) {
                        Label("Contraction Timer", systemImage: "timer")
                    }
                    NavigationLink(destination: HealthFacilityMapView(viewModel: viewModel)) {
                        Label("Nearby Services", systemImage: "map")
                    }
                    NavigationLink(destination: VaccinationTrackerView(viewModel: viewModel)) {
                        Label("Vaccinations", systemImage: "cross.case")
                    }
                    NavigationLink(destination: PharmacyView(viewModel: viewModel)) {
                        Label("Pharmacy", systemImage: "pills")
                    }
                }

                Section(header: Text("Services")) {
                    Button(action: {}) {
                        Label("Telehealth", systemImage: "video")
                    }
                    .disabled(viewModel.userProfile?.tier == SubscriptionTier.free)

                    Button(action: {}) {
                        Label("Mental Health", systemImage: "heart")
                    }
                    .disabled(viewModel.userProfile?.tier != SubscriptionTier.vip)
                }

                Section(header: Text("Recent Symptoms")) {
                    ForEach(viewModel.symptoms, id: \.self) { symptom in
                        VStack(alignment: .leading) {
                            Text(symptom.symptomName).font(.headline)
                            Text("Intensity: \(symptom.intensity)")
                        }
                    }
                }
            }
            .navigationTitle("Glow9 Dashboard")
            .onAppear {
                viewModel.loadData()
            }
        }
    }
}
