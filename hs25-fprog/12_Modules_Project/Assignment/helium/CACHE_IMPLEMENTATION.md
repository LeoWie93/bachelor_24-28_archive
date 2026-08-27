# Caching Implementation Outline

## Goal
Implement a caching mechanism to optimize performance when building associations between ideas.

## Steps to Implement

### 1. Create a Cache Module
- Create a new module `He.Cache` in the `lib/He/` directory
- This module will handle all caching operations

### 2. Define Cache Data Structures
- Create data types to represent:
  - Cached idea content
  - Associations between ideas
  - The overall cache state

### 3. Initialize Cache at Startup
- Create a function to load all ideas from filesystem at application startup
- Build initial associations
- Store this in an MVar or TVar for thread-safe access

### 4. Update Cache Operations
- Implement functions to:
  - Add a new idea to cache
  - Update an existing idea in cache
  - Remove an idea from cache
  - Get all ideas from cache
  - Get associations from cache

### 5. Modify Web Module
- Update `He.Web` to use the cache instead of direct filesystem operations
- Replace filesystem operations with cache operations where appropriate
- Ensure all routes (GET, POST, DELETE) use the cache

### 6. Handle Cache Invalidation
- Consider how to handle manual file changes
- Optionally add a mechanism to rebuild cache if needed

### 7. Testing
- Add tests to verify cache behavior
- Ensure performance improvements are measured

## Implementation Tips
- Start with the simplest implementation first
- Focus on the core operations (add, update, delete, get)
- Consider thread safety when accessing the cache
- Keep the cache structure simple initially
- Only optimize further if performance testing shows it's needed