package empire.digiprem.nativeiostocompose

import platform.UIKit.UIViewController

interface NativeViewFactory {
    fun createButtonView(label: String,onClick:()->Unit): UIViewController
}