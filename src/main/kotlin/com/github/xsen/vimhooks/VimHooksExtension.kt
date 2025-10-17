package com.github.xsen.vimhooks

import com.intellij.openapi.diagnostic.logger
import com.maddyhome.idea.vim.extension.VimExtension
import com.maddyhome.idea.vim.api.injector

class VimHooksExtension : VimExtension {
    companion object {
        val logger = logger<VimHooksExtension>()
    }

    override fun getName() = "vim-hooks"

    override fun init() {
        logger.debug("init IDEA Vim-hooks extension")
        injector.listenersNotifier.modeChangeListeners.add(VimHooksModeChangeListener())
    }
}