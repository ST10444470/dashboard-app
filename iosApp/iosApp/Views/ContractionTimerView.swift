import SwiftUI
import shared

struct ContractionTimerView: View {
    @ObservedObject var viewModel: DashboardViewModel
    @State private var timerRunning = false
    @State private var startTime: Date? = nil

    var body: some View {
        VStack(spacing: 20) {
            Button(action: {
                if timerRunning {
                    let endTime = Int64(Date().timeIntervalSince1970 * 1000)
                    let start = Int64(startTime!.timeIntervalSince1970 * 1000)

                    var interval: Int64? = nil
                    if let last = viewModel.contractions.first {
                        interval = (start - last.startTime) / 1000
                    }

                    viewModel.logContraction(startTime: start, endTime: endTime, interval: interval)
                    timerRunning = false
                } else {
                    startTime = Date()
                    timerRunning = true
                }
            }) {
                Text(timerRunning ? "STOP" : "START CONTRACTION")
                    .font(.headline)
                    .foregroundColor(.white)
                    .frame(width: 200, height: 200)
                    .background(timerRunning ? Color.red : Color.pink)
                    .clipShape(Circle())
            }

            Text("History")
                .font(.title2)
                .padding(.top)

            List(viewModel.contractions, id: \.self) { log in
                HStack {
                    VStack(alignment: .leading) {
                        Text("Duration: \(log.durationSeconds)s")
                        Text("Interval: \(log.intervalSeconds?.intValue ?? 0)s")
                            .font(.caption)
                            .foregroundColor(.gray)
                    }
                }
            }
        }
        .navigationTitle("Contraction Timer")
    }
}
