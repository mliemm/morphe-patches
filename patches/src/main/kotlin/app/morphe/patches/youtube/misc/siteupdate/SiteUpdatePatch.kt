/*
 * Copyright 2026 mliemm.
 *
 * See the included NOTICE file for GPLv3 Section 7 terms that apply to Morphe contributions.
 */

package app.morphe.patches.youtube.misc.siteupdate

import app.morphe.patcher.extensions.InstructionExtensions.addInstruction
import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml
import app.morphe.patches.youtube.misc.extension.sharedExtensionPatch
import app.morphe.patches.youtube.shared.YouTubeActivityOnCreateFingerprint

private const val EXTENSION_CLASS =
    "Lapp/morphe/extension/youtube/patches/SiteUpdate;"

private const val REQUEST_INSTALL_PACKAGES_PERMISSION = "android.permission.REQUEST_INSTALL_PACKAGES"

/**
 * Asks patch.mliem.com once a day for a newer build of this app, and installs it from there.
 */
internal val siteUpdatePatch = patch(
    description = "Offers a newer build from patch.mliem.com when the main activity opens.",
) {
    dependsOn(sharedExtensionPatch)

    execute {
        // The installer session this app opens needs the permission, or Android refuses it.
        resourceXml("AndroidManifest.xml").use { manifest ->
            if (manifest.elements("uses-permission").none {
                    it.attribute("android:name") == REQUEST_INSTALL_PACKAGES_PERMISSION
                }
            ) {
                manifest.root.appendChild("uses-permission") {
                    setAttribute("android:name", REQUEST_INSTALL_PACKAGES_PERMISSION)
                }
            }
        }

        YouTubeActivityOnCreateFingerprint.method.addInstruction(
            0,
            "invoke-static/range { p0 .. p0 }, $EXTENSION_CLASS->onMainActivityCreate(Landroid/app/Activity;)V",
        )
    }
}
