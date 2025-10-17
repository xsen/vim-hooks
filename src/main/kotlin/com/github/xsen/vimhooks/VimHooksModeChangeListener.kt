package com.github.xsen.vimhooks

import com.maddyhome.idea.vim.api.VimEditor
import com.maddyhome.idea.vim.common.ModeChangeListener
import com.maddyhome.idea.vim.state.mode.Mode
import com.intellij.openapi.diagnostic.logger

class VimHooksModeChangeListener : ModeChangeListener {

    companion object {
        val logger = logger<VimHooksModeChangeListener>()
    }
    override fun modeChanged(
        editor: VimEditor,
        oldMode: Mode
    ) {
        logger.debug("modeChanged: $oldMode")
    }
}