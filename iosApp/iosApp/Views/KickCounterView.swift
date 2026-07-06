import SwiftUI
import shared

struct KickCounterView: View {
    @ObservedObject var viewModel: DashboardViewModel

    var body: some View {
        VStack(spacing: 20) {
            let currentSession = viewModel.kicks.first

            Text("Kicks this session: \(currentSession?.kickCount ?? 0)")
                .font(.largeTitle)
                .padding()

            Button(action: {
                viewModel.recordKick()
            }) {
                Text("TAP TO RECORD KICK")
                    .font(.headline)
                    .foregroundColor(.white)
                    .frame(width: 200, height: 200)
                    .background(Color.pink)
                    .clipShape(Circle())
            }

            Button("Start New Session") {
                viewModel.startKickSession()
            }
            .padding()

            List {
                Section(header: Text("Recent Sessions")) {
                    ForEach(viewModel.kicks, id: \.self) { log in
                        HStack {
                            Text("\(log.kickCount) kicks")
                            Spacer()
                            Text("\(log.durationMinutes?.intValue ?? 0) min")
                                .foregroundColor(.gray)
                        }
                    }
                }
            }
        }
        .navigationTitle("Kick Counter")
    }
}
