import SwiftUI
import shared

@main
struct iOSApp: App {
    let sdk = Glow9SDK(databaseDriverFactory: DatabaseDriverFactory())

    var body: some Scene {
        WindowGroup {
            ContentView(sdk: sdk)
        }
    }
}
