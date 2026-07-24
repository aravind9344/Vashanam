from faster_whisper import WhisperModel

print("Loading Whisper model...")

model = WhisperModel(
    "small",
    device="cpu",
    compute_type="int8"
)

print("Whisper Server Ready!")

while True:

    file = input("Audio File: ")

    segments, info = model.transcribe(
        file,
        beam_size=5
    )

    print("Detected Language:", info.language)

    text = ""

    for segment in segments:
        text += segment.text + " "

    print("RESULT:", text.strip())