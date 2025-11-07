package com.hello


import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages

class HelloAction : AnAction() {
    override fun actionPerformed(e: AnActionEvent) {
        val username = System.getProperty("user.name")
        Messages.showMessageDialog(
            "Привет, $username!",
            "Приветствие",
            Messages.getInformationIcon()
        )
    }
}
