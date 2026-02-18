# Kotlin Multiplatform (KMP): Native Component Integration

This tutorial details the methodology for encapsulating native UI components (SwiftUI for iOS and Jetpack Compose for Android) within a shared interface using Compose Multiplatform.

📋 Prerequisites

- iOS environment: macOS with Xcode installed.
- Android environment: Android Studio with the Android SDK up to date.
- Project structure: a standard KMP project with `composeApp` and `iosApp` modules.

---

## 1. Contract Definition (Common Main)

The first step is to define the component API in the shared code using the `expect` keyword. This lets you use the component in `App.kt` without worrying about platform-specific implementation details.

File: `composeApp/src/commonMain/.../NativeButton.kt`

```kotlin
@Composable
expect fun NativeButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
)
```

---

## 2. Platform Implementations (Actual)

### 🤖 Android: Direct usage

On Android, you can use Material 3 components or an `AndroidView` depending on your needs.

File: `composeApp/src/androidMain/.../NativeButton.android.kt`

```kotlin
@Composable
actual fun NativeButton(modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier,
    ) {
        Text(text = "Android Native Button")
    }
}
```

---

### 🍎 iOS: The UIKit / SwiftUI bridge

For iOS, we use Compose ↔ UIKit interop (via `UIKitViewController`) and we rely on a factory to keep a clean separation between Compose and native view creation.

File: `composeApp/src/iosMain/.../NativeButton.ios.kt`

```kotlin
@Composable
actual fun NativeButton(modifier: Modifier, onClick: () -> Unit) {
    val factory = LocalNativeViewFactory.current
    UIKitViewController(
        factory = {
            factory.createButtonView(label = "iOS Native Button", onClick = onClick)
        },
        modifier = modifier.width(300.dp).height(48.dp),
    )
}
```

---

## 3. Injection Architecture (iOS)

To avoid tight coupling, define a factory interface in Kotlin that the Swift project will implement.

File: `composeApp/src/iosMain/.../NativeViewFactory.kt`

```kotlin
interface NativeViewFactory {
    fun createButtonView(label: String, onClick: () -> Unit): UIViewController
}

val LocalNativeViewFactory = staticCompositionLocalOf<NativeViewFactory> {
    error("NativeViewFactory not provided")
}
```

Entry point ViewController:

File: `composeApp/src/iosMain/.../MainViewController.kt`

```kotlin
fun MainViewController(nativeViewFactory: NativeViewFactory) = ComposeUIViewController {
    CompositionLocalProvider(LocalNativeViewFactory provides nativeViewFactory) {
        App()
    }
}
```

---

## 4. Native SwiftUI Implementation (`iosApp`)

Here we create the actual SwiftUI component and wrap it for Kotlin by returning a `UIViewController`.

File: `iosApp/iosApp/NativeComponents.swift` (or `SimpleIOSButton.swift` in this project)

```swift
import SwiftUI
import ComposeApp

class IOSNativeViewFactory: NativeViewFactory {
    static let shared = IOSNativeViewFactory()

    func createButtonView(label: String, onClick: @escaping () -> Void) -> UIViewController {
        let view = SimpleSwiftUIButton(label: label, action: onClick)
        return UIHostingController(rootView: view) // Bridge SwiftUI -> UIKit
    }
}

struct SimpleSwiftUIButton: View {
    let label: String
    let action: () -> Void

    var body: some View {
        Button(action: action) {
            Text(label).bold().frame(maxWidth: .infinity)
        }
        .buttonStyle(.borderedProminent)
    }
}
```

---

## 5. Usage in the Application

The `NativeButton` component is now available in your shared code like any other Composable.

File: `composeApp/src/commonMain/.../App.kt`

```kotlin
@Composable
fun App() {
    MaterialTheme {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            var counter by remember { mutableStateOf(0) }

            NativeButton { counter++ }

            Text("Counter: $counter")
        }
    }
}
```

---

## 📸 Previews

<div style="display:flex; flex-direction:row; gap:8px; align-items:center;">

<figure style="margin:0; text-align:center;">
  <figcaption style="font-size:0.95rem; color:#555;">iOS Preview</figcaption>
  <img src="capture/ios_preview.png" alt="iOS preview" width="180" />
</figure>

<figure style="margin:0; text-align:center;">
  <figcaption style="font-size:0.95rem; color:#555;">Android Preview</figcaption>
  <img src="capture/android_preview.png" alt="Android preview" width="180" />
</figure>

</div>

---

## 🚀 Setup & Testing

- Generate the frameworks:

```bash
./gradlew :composeApp:assembleDebug
```

- Android: Run the `composeApp` module from Android Studio.
- iOS: Open `iosApp/iosApp.xcworkspace` in Xcode and run the project on the simulator.

> Note: Using `UIHostingController` on iOS is the recommended approach to integrate complex SwiftUI views into a UIKit hierarchy, which is then consumed by Compose Multiplatform.
