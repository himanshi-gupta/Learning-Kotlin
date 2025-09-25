# Learning Kotlin

This repository contains concise code snippets and example modules illustrating key Kotlin concepts through hands-on challenges.

## 🔍 Key Modules & Challenges

### 1. Kotlin Fundamentals  
- **String Pools & Identity vs Equality**  
  Demonstrates the difference between `==` and `===` with strings, and how using `String.intern()` can help reduce memory duplication.  

- **Extension Function: `List<Int>.secondLargest()`**  
  Implements a safe extension function to return the second largest integer, handling duplicates and edge cases (e.g. empty or single-element lists).  

- **Data Classes**  
  Defines a `User` data class and compares `copy()`, `hashCode()`, and `toString()` behaviors against a normal class.  

---

### 2. Coroutines & Structured Concurrency  
- Simulates three API calls: `fetchUser()`, `fetchPosts()`, `fetchComments()`.  
- **Sequential execution** — runs the calls one after another.  
- **Parallel execution** — launches the calls concurrently and awaits results.  
- **Robust error handling** — if one API fails, the others continue safely and partial results are handled gracefully.  
