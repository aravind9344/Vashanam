import os
import asyncio
from dotenv import load_dotenv
from deepgram import DeepgramClient, LiveTranscriptionEvents, LiveOptions
import sounddevice as sd

load_dotenv()

API_KEY = os.getenv("DEEPGRAM_API_KEY")

if not API_KEY:
    print("❌ API key missing")
    exit()

deepgram = DeepgramClient(API_KEY)


async def main():

    connection = deepgram.listen.asynclive.v("1")

    async def on_message(self, result, **kwargs):
        transcript = result.channel.alternatives[0].transcript

        if transcript:
            print("You said:", transcript)


    connection.on(
        LiveTranscriptionEvents.Transcript,
        on_message
    )


    options = LiveOptions(
        model="nova-3",
        language="en",
        encoding="linear16",
        sample_rate=16000,
        channels=1
    )


    await connection.start(options)


    print("🎤 Listening...")


    def microphone_callback(indata, frames, time, status):

        if status:
            print(status)

        asyncio.run_coroutine_threadsafe(
            connection.send(indata.tobytes()),
            loop
        )


    loop = asyncio.get_running_loop()


    with sd.InputStream(
        samplerate=16000,
        channels=1,
        dtype="int16",
        callback=microphone_callback
    ):

        while True:
            await asyncio.sleep(1)


asyncio.run(main())