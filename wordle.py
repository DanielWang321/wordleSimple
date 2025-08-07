import random

WORDS = ["PYTHON", "JAVAS", "CODES", "STEEL", "GAMES"]
WORD_LENGTH = 5
MAX_GUESSES = 6

secret_word = random.choice(WORDS)
guesses = 0

print(f"Guess the {WORD_LENGTH}-letter word. You have {MAX_GUESSES} tries.")

while guesses < MAX_GUESSES:
    guess = input("Enter your guess: ").upper()

    if len(guess) != WORD_LENGTH:
        print(f"Your guess must be {WORD_LENGTH} letters long.")
        continue
    
    guesses += 1
    if guess == secret_word:
        print(f"You got it! The word was {secret_word}.")
        break
    
    feedback = ""
    for i in range(WORD_LENGTH):
        if guess[i] == secret_word[i]:
            feedback += f"[{guess[i]}] " # Correct position
        elif guess[i] in secret_word:
            feedback += f"({guess[i]}) " # Wrong position
        else:
            feedback += "[_] " # Not in word
    
    print(feedback)
    print(f"You have {MAX_GUESSES - guesses} guesses left.")

if guess != secret_word:
    print(f"Game over! The word was {secret_word}.")