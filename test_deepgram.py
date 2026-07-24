from dotenv import load_dotenv
import os

load_dotenv()

api_key = os.getenv("DEEPGRAM_API_KEY")

if not api_key:
    print("❌ DEEPGRAM_API_KEY not found in .env")
else:
    print("✅ Deepgram API Key loaded successfully!")
    print("Key starts with:", api_key[:8] + "...")