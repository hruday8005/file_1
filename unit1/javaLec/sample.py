# simple_chatbot.py

def chatbot():
    print("Chatbot: Hello! I am your chatbot. Type 'bye' to exit.")

    while True:
        user_input = input("You: ").lower()

        if user_input == "bye":
            print("Chatbot: Goodbye! Have a nice day.")
            break

        elif "hello" in user_input or "hi" in user_input:
            print("Chatbot: Hello there!")

        elif "how are you" in user_input:
            print("Chatbot: I am fine. How can I help you?")

        elif "your name" in user_input:
            print("Chatbot: I am a simple Python chatbot.")

        elif "time" in user_input:
            from datetime import datetime
            now = datetime.now()
            print("Chatbot: Current time is", now.strftime("%H:%M:%S"))

        elif "date" in user_input:
            from datetime import datetime
            today = datetime.now()
            print("Chatbot: Today's date is", today.strftime("%d-%m-%Y"))

        else:
            print("Chatbot: Sorry, I don't understand that.")

if __name__ == "__main__":
    chatbot()
