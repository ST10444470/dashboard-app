import SwiftUI
import MapKit
import shared

struct HealthFacilityMapView: View {
    @ObservedObject var viewModel: DashboardViewModel

    // Default region (Sandton area based on mock data)
    @State private var region = MKCoordinateRegion(
        center: CLLocationCoordinate2D(latitude: -26.1076, longitude: 28.0567),
        span: MKCoordinateSpan(latitudeDelta: 0.1, longitudeDelta: 0.1)
    )

    var body: some View {
        Map(coordinateRegion: $region, annotationItems: viewModel.healthFacilities) { facility in
            MapAnnotation(coordinate: CLLocationCoordinate2D(latitude: facility.latitude, longitude: facility.longitude)) {
                VStack {
                    Image(systemName: iconForType(facility.type))
                        .foregroundColor(colorForType(facility.type))
                        .padding(8)
                        .background(Color.white)
                        .clipShape(Circle())
                        .shadow(radius: 3)

                    Text(facility.name)
                        .font(.caption2)
                        .padding(2)
                        .background(Color.white.opacity(0.8))
                        .cornerRadius(4)
                }
            }
        }
        .navigationTitle("Health Facilities")
        .edgesIgnoringSafeArea(.bottom)
    }

    func iconForType(_ type: FacilityType) -> String {
        switch type {
        case .gp: return "person.fill"
        case .gynaecologist: return "figure.and.child.holdinghands"
        case .pharmacy: return "pills.fill"
        case .dermatologist: return "face.smiling"
        default: return "mappin.circle.fill"
        }
    }

    func colorForType(_ type: FacilityType) -> Color {
        switch type {
        case .gp: return .blue
        case .gynaecologist: return .pink
        case .pharmacy: return .green
        case .dermatologist: return .orange
        default: return .red
        }
    }
}
