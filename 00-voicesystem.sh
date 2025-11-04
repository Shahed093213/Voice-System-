#!/system/bin/sh
# VoiceSystem module activation script
if [ -f /data/adb/modules/voicesystem/enable ]; then
    echo "VoiceSystem active"
    # inject libvoicesystem.so here (system-level audio hook)
fi