package com.wmods.wppenhacer.xposed.features.others

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.SharedPreferences
import android.view.View
import android.widget.Toast
import com.wmods.wppenhacer.xposed.core.Feature
import com.wmods.wppenhacer.xposed.features.providers.ContextMenuActionProvider
import com.wmods.wppenhacer.xposed.utils.Utils

class CopySelectionMessage(classLoader: ClassLoader, xprefs: SharedPreferences) :
    Feature(classLoader, xprefs) {

    override fun doHook() {
        if (!xprefs.getBoolean("copy_selection_message", false)) return

        ContextMenuActionProvider.register { activity, _, wpp ->
            val messageText = wpp.messageStr ?: ""
            if (messageText.isEmpty()) return@register null

            ContextMenuActionProvider.ContextMenuAction(title = "Copy") {
                val clipboard = activity.getSystemService(Context.CLIPBOARD_SERVICE)
                        as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("message", messageText))
                Toast.makeText(activity, "Copied", Toast.LENGTH_SHORT).show()

                // Close selection mode (removes the highlight)
                val closeId = Utils.getID("action_mode_close_button", "id")
                activity.findViewById<View>(closeId)?.performClick()
            }
        }
    }

    override fun getPluginName(): String = "Copy Selection Message"
    }
