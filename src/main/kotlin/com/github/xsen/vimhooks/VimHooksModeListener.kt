package com.github.xsen.vimhooks

import com.intellij.openapi.command.CommandEvent
import com.intellij.openapi.command.CommandListener
import com.intellij.openapi.diagnostic.logger
import com.maddyhome.idea.vim.VimPlugin
import com.maddyhome.idea.vim.api.VimInjector
import org.apache.commons.lang3.StringUtils

class VimHooksModeListener : CommandListener {
    private val ACTION = arrayOf("Escape", "Esc", "VimInsertExitModeAction")

    companion object {
        val logger = logger<VimHooksModeListener>()
    }

    override fun beforeCommandFinished(commandEvent: CommandEvent) {

        val commandName = commandEvent.commandName

        logger.debug("beforeCommandFinished: $commandName")
        if (StringUtils.isBlank(commandName)) {
            return
        }
        if (commandName in ACTION) {
            // switch to ENGLISH layout
            logger.debug("switch to ENGLISH layout")
            return
        }
    }
}