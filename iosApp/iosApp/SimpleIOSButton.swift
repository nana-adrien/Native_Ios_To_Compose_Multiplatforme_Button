//
//  SimpleIOSButton.swift
//  iosApp
//
//  Created by Digiprem on 18/02/2026.
//

import SwiftUI
import ComposeApp

class IOSNativeViewFactory: NativeViewFactory{
	
	static let shared=IOSNativeViewFactory()
	
	
	func createButtonView(label: String, onClick: @escaping () -> Void) -> UIViewController {
		let view = SimpleIOSButton(label:label,action: onClick)
		
		return UIHostingController(rootView:view)
	}
	
	
	
}

struct SimpleIOSButton: View {
	var label:String
	var action:()->Void
	
	
    var body: some View {
		Button(action: action, label: {
			Text(label).font(.headline)
		})
    }
}

#Preview {
    SimpleIOSButton(
		label: "Text", action: {
			print("Native ios buton click")
		}
	)
}
