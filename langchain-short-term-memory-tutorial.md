# LangChain Short-Term Memory Tutorial

## Table of Contents
1. [Introduction](#introduction)
2. [What is Short-Term Memory?](#what-is-short-term-memory)
3. [Types of Short-Term Memory](#types-of-short-term-memory)
4. [Setup and Installation](#setup-and-installation)
5. [ConversationBufferMemory](#conversationbuffermemory)
6. [ConversationBufferWindowMemory](#conversationbufferwindowmemory)
7. [ConversationSummaryMemory](#conversationsummarymemory)
8. [ConversationSummaryBufferMemory](#conversationsummarybuffermemory)
9. [Practical Examples](#practical-examples)
10. [Best Practices](#best-practices)

---

## Introduction

LangChain's memory system allows AI applications to maintain context across multiple interactions. Short-term memory is essential for creating conversational AI that remembers recent interactions and provides contextually relevant responses.

## What is Short-Term Memory?

Short-term memory in LangChain stores recent conversation history to maintain context within a single session. Unlike long-term memory (which uses vector stores), short-term memory:

- **Temporary**: Exists only during the current session
- **Fast**: Quick access without database queries
- **Context-aware**: Maintains conversation flow
- **Limited**: Has capacity constraints to avoid token limits

## Types of Short-Term Memory

| Type | Description | Use Case | Token Usage |
|------|-------------|----------|-------------|
| **ConversationBufferMemory** | Stores all messages | Short conversations | High |
| **ConversationBufferWindowMemory** | Stores last N messages | Focused context | Medium |
| **ConversationSummaryMemory** | Stores summarized history | Long conversations | Low |
| **ConversationSummaryBufferMemory** | Hybrid approach | Balanced context | Variable |

---

## Setup and Installation

### Prerequisites

```bash
# Install LangChain
pip install langchain langchain-openai

# Or for specific providers
pip install langchain-anthropic  # For Claude
pip install langchain-google-genai  # For Gemini
```

### Environment Setup

```python
import os
from langchain_openai import ChatOpenAI
from langchain.chains import ConversationChain
from langchain.memory import (
    ConversationBufferMemory,
    ConversationBufferWindowMemory,
    ConversationSummaryMemory,
    ConversationSummaryBufferMemory
)

# Set your API key
os.environ["OPENAI_API_KEY"] = "your-api-key-here"

# Initialize LLM
llm = ChatOpenAI(temperature=0.7, model="gpt-3.5-turbo")
```

---

## ConversationBufferMemory

**Best for**: Short conversations where you need full context.

### Basic Usage

```python
from langchain.memory import ConversationBufferMemory
from langchain.chains import ConversationChain

# Initialize memory
memory = ConversationBufferMemory()

# Create conversation chain
conversation = ConversationChain(
    llm=llm,
    memory=memory,
    verbose=True
)

# Have a conversation
response1 = conversation.predict(input="Hi, my name is Alice")
print(response1)
# Output: "Hello Alice! Nice to meet you. How can I help you today?"

response2 = conversation.predict(input="What's my name?")
print(response2)
# Output: "Your name is Alice, as you just told me!"

# View memory
print(memory.load_memory_variables({}))
```

### Advanced Features

```python
# Custom memory key
memory = ConversationBufferMemory(
    memory_key="chat_history",
    return_messages=True  # Return as Message objects
)

# Add messages manually
memory.save_context(
    {"input": "Hi, I'm learning Python"},
    {"output": "That's great! Python is an excellent language to learn."}
)

# Clear memory
memory.clear()

# Get specific format
print(memory.buffer)  # String format
print(memory.chat_memory.messages)  # Message objects
```

---

## ConversationBufferWindowMemory

**Best for**: Maintaining focus on recent context while avoiding token limits.

### Basic Usage

```python
from langchain.memory import ConversationBufferWindowMemory

# Keep only last 3 interactions
memory = ConversationBufferWindowMemory(k=3)

conversation = ConversationChain(
    llm=llm,
    memory=memory,
    verbose=True
)

# Have multiple interactions
responses = []
questions = [
    "My favorite color is blue",
    "I live in New York",
    "I work as a software engineer",
    "I love pizza",
    "What's my favorite color?"  # This might be forgotten!
]

for question in questions:
    response = conversation.predict(input=question)
    responses.append(response)
    print(f"Q: {question}")
    print(f"A: {response}\n")
```

### Sliding Window Example

```python
# Configure window size
memory = ConversationBufferWindowMemory(
    k=2,  # Only keep last 2 exchanges
    return_messages=True
)

conversation = ConversationChain(llm=llm, memory=memory)

# Interaction 1
conversation.predict(input="I'm planning a trip to Paris")
# Interaction 2
conversation.predict(input="I want to visit the Eiffel Tower")
# Interaction 3
conversation.predict(input="What's the best time to visit?")
# Interaction 4 (Paris mention from Interaction 1 might be lost)
conversation.predict(input="What city did I mention earlier?")
```

---

## ConversationSummaryMemory

**Best for**: Long conversations where you need to preserve key information without using too many tokens.

### Basic Usage

```python
from langchain.memory import ConversationSummaryMemory

# Initialize with summary capability
memory = ConversationSummaryMemory(llm=llm)

conversation = ConversationChain(
    llm=llm,
    memory=memory,
    verbose=True
)

# Have a longer conversation
conversation.predict(input="Hi, I'm a data scientist working on ML models")
conversation.predict(input="I'm particularly interested in NLP and transformers")
conversation.predict(input="I've been using PyTorch for the last 3 years")
conversation.predict(input="Currently working on a chatbot project")

# View the summary instead of full history
print(memory.load_memory_variables({}))
# Output: A concise summary of the conversation
```

### Summary Buffer Example

```python
# Configure summary behavior
memory = ConversationSummaryMemory(
    llm=llm,
    return_messages=True,
    memory_key="chat_history"
)

# Add context
for i in range(10):
    conversation.predict(input=f"Tell me fact number {i+1} about Python")

# The memory will contain a summary, not all 10 exchanges
print(memory.buffer)
```

---

## ConversationSummaryBufferMemory

**Best for**: Balanced approach - keeps recent messages in full and summarizes older ones.

### Basic Usage

```python
from langchain.memory import ConversationSummaryBufferMemory

# Hybrid memory: keep recent + summarize old
memory = ConversationSummaryBufferMemory(
    llm=llm,
    max_token_limit=100  # Summarize when exceeding this
)

conversation = ConversationChain(
    llm=llm,
    memory=memory,
    verbose=True
)

# Long conversation
topics = [
    "I'm learning about machine learning",
    "Neural networks are fascinating",
    "I'm building a recommendation system",
    "I need help with model evaluation",
    "What metrics should I use?"
]

for topic in topics:
    conversation.predict(input=topic)

# Recent messages are kept in full, older ones summarized
print(memory.load_memory_variables({}))
```

### Token Management

```python
# Configure token limits
memory = ConversationSummaryBufferMemory(
    llm=llm,
    max_token_limit=200,  # Start summarizing after 200 tokens
    return_messages=True
)

# Monitor token usage
print(f"Current tokens: {memory.chat_memory.messages}")
print(f"Summary: {memory.moving_summary_buffer}")
```

---

## Practical Examples

### Example 1: Customer Support Bot

```python
from langchain.prompts import PromptTemplate
from langchain.chains import LLMChain

# Custom prompt for customer support
template = """You are a helpful customer support agent.
Use the conversation history to provide personalized assistance.

Conversation History:
{chat_history}

Customer: {input}
Agent:"""

prompt = PromptTemplate(
    input_variables=["chat_history", "input"],
    template=template
)

memory = ConversationBufferWindowMemory(
    k=5,  # Remember last 5 interactions
    memory_key="chat_history"
)

chain = LLMChain(
    llm=llm,
    prompt=prompt,
    memory=memory,
    verbose=True
)

# Customer interaction
print(chain.predict(input="Hi, I have an issue with my order"))
print(chain.predict(input="My order number is #12345"))
print(chain.predict(input="It hasn't arrived yet"))
print(chain.predict(input="When will it arrive?"))
```

### Example 2: Educational Tutor

```python
# Tutor with summary memory for long learning sessions
memory = ConversationSummaryMemory(llm=llm)

template = """You are a patient programming tutor.
Previous discussion: {history}

Student: {input}
Tutor:"""

prompt = PromptTemplate(
    input_variables=["history", "input"],
    template=template
)

tutor_chain = LLMChain(
    llm=llm,
    prompt=prompt,
    memory=memory
)

# Learning session
tutor_chain.predict(input="I want to learn about Python functions")
tutor_chain.predict(input="Can you explain parameters and arguments?")
tutor_chain.predict(input="What about return values?")
tutor_chain.predict(input="Can we do a coding exercise?")
```

### Example 3: Multi-turn Task Assistant

```python
from langchain.chains import ConversationChain
from langchain.memory import ConversationSummaryBufferMemory

# Balanced memory for task tracking
memory = ConversationSummaryBufferMemory(
    llm=llm,
    max_token_limit=150
)

assistant = ConversationChain(
    llm=llm,
    memory=memory,
    verbose=True
)

# Task-oriented conversation
assistant.predict(input="I need to organize a team meeting")
assistant.predict(input="We have 5 team members")
assistant.predict(input="The meeting should be next week")
assistant.predict(input="We need to discuss the Q4 roadmap")
assistant.predict(input="Can you summarize what we've planned?")
```

### Example 4: Memory with Specific Keys

```python
from langchain.memory import ConversationBufferMemory
from langchain.chains import ConversationChain

# Multiple memory instances for different contexts
user_memory = ConversationBufferMemory(memory_key="user_context")
task_memory = ConversationBufferMemory(memory_key="task_context")

# User profile conversation
user_memory.save_context(
    {"input": "My name is Bob"},
    {"output": "Nice to meet you, Bob!"}
)

# Task tracking
task_memory.save_context(
    {"input": "I need to finish the report"},
    {"output": "I'll help you with the report"}
)

# Access specific memories
print("User Context:", user_memory.load_memory_variables({}))
print("Task Context:", task_memory.load_memory_variables({}))
```

---

## Best Practices

### 1. Choose the Right Memory Type

```python
# Short, focused conversations
memory = ConversationBufferWindowMemory(k=3)

# Long, detailed conversations
memory = ConversationSummaryMemory(llm=llm)

# Balanced approach
memory = ConversationSummaryBufferMemory(llm=llm, max_token_limit=200)
```

### 2. Monitor Token Usage

```python
from langchain.callbacks import get_openai_callback

memory = ConversationBufferMemory()
conversation = ConversationChain(llm=llm, memory=memory)

with get_openai_callback() as cb:
    conversation.predict(input="Hello!")
    print(f"Tokens used: {cb.total_tokens}")
    print(f"Cost: ${cb.total_cost}")
```

### 3. Clear Memory When Needed

```python
# Clear memory for new session
memory.clear()

# Or create new memory instance
memory = ConversationBufferMemory()
```

### 4. Save and Load Memory

```python
import json

# Save memory to file
memory_vars = memory.load_memory_variables({})
with open('conversation_memory.json', 'w') as f:
    json.dump(memory_vars, f)

# Load memory from file
with open('conversation_memory.json', 'r') as f:
    loaded_memory = json.load(f)

# Restore to new memory instance
new_memory = ConversationBufferMemory()
# Manually restore context
```

### 5. Handle Memory Errors

```python
try:
    response = conversation.predict(input=user_input)
except Exception as e:
    print(f"Memory error: {e}")
    memory.clear()  # Reset on error
    response = "I apologize, let's start fresh."
```

### 6. Combine with Prompts

```python
from langchain.prompts import ChatPromptTemplate, MessagesPlaceholder

prompt = ChatPromptTemplate.from_messages([
    ("system", "You are a helpful assistant with conversation memory."),
    MessagesPlaceholder(variable_name="chat_history"),
    ("human", "{input}")
])

memory = ConversationBufferMemory(
    memory_key="chat_history",
    return_messages=True
)

chain = ConversationChain(
    llm=llm,
    prompt=prompt,
    memory=memory
)
```

---

## Performance Comparison

```python
import time

def measure_performance(memory_type, num_interactions=10):
    conversation = ConversationChain(llm=llm, memory=memory_type)

    start_time = time.time()
    for i in range(num_interactions):
        conversation.predict(input=f"Tell me fact {i+1}")
    end_time = time.time()

    return end_time - start_time

# Compare different memory types
buffer_time = measure_performance(ConversationBufferMemory())
window_time = measure_performance(ConversationBufferWindowMemory(k=3))
summary_time = measure_performance(ConversationSummaryMemory(llm=llm))

print(f"Buffer Memory: {buffer_time:.2f}s")
print(f"Window Memory: {window_time:.2f}s")
print(f"Summary Memory: {summary_time:.2f}s")
```

---

## Common Pitfalls and Solutions

### Pitfall 1: Token Limit Exceeded

```python
# Problem: Buffer memory grows too large
memory = ConversationBufferMemory()  # Can exceed token limits

# Solution: Use window or summary memory
memory = ConversationBufferWindowMemory(k=5)
# Or
memory = ConversationSummaryMemory(llm=llm)
```

### Pitfall 2: Lost Context

```python
# Problem: Window too small
memory = ConversationBufferWindowMemory(k=1)  # Only remembers last exchange

# Solution: Increase window or use summary buffer
memory = ConversationBufferWindowMemory(k=5)
# Or
memory = ConversationSummaryBufferMemory(llm=llm, max_token_limit=200)
```

### Pitfall 3: Memory Persistence

```python
# Problem: Memory lost between sessions
# Solution: Implement persistence

import pickle

# Save memory
with open('memory.pkl', 'wb') as f:
    pickle.dump(memory, f)

# Load memory
with open('memory.pkl', 'rb') as f:
    memory = pickle.load(f)
```

---

## Conclusion

LangChain's short-term memory system provides flexible options for maintaining conversational context:

- **ConversationBufferMemory**: Simple, full history
- **ConversationBufferWindowMemory**: Focused, recent context
- **ConversationSummaryMemory**: Efficient, summarized history
- **ConversationSummaryBufferMemory**: Balanced, hybrid approach

Choose based on your use case, token budget, and context requirements.

## Resources

- [LangChain Documentation](https://python.langchain.com/docs/modules/memory/)
- [LangChain Memory Types](https://python.langchain.com/docs/modules/memory/types/)
- [LangChain GitHub](https://github.com/langchain-ai/langchain)

---

**Happy Building with LangChain! 🦜⛓️**
