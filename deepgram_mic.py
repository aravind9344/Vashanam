import os
import sounddevice as sd
from dotenv import load_dotenv

from deepgram import DeepgramClient
from deepgram.core.events import EventType
from deepgram.listen.v2.types import (
    ListenV2Connected,
    ListenV2TurnInfo,
    ListenV2FatalError
)

load_dotenv()

client = DeepgramClient(
    api_key=os.getenv("DEEPGRAM_API_KEY")
)

print("🎤 Starting microphone...")


with client.listen.v2.connect(
        model="flux-general-en"
) as connection:


    def on_message(message):

        if isinstance(message, ListenV2TurnInfo):

            text = message.transcript

            if text:
                print("You:", text)


    connection.on(
        EventType.MESSAGE,
        on_message
    )


    def audio_callback(indata, frames, time, status):

        if status:
            print(status)

        connection.send_media(
            bytes(indata)
        )


    with sd.RawInputStream(
            samplerate=16000,
            channels=1,
            dtype="int16",
            callback=audio_callback
    ):

        print("Listening... Speak now")

        connection.start_listening()