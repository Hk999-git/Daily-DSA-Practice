"""Day 01 — Python lists, loops, and dictionaries.

Learning exercise, not a completed solution.
Run examples: python python-learning/day-01-lists-and-loops.py
After implementing the exercises, uncomment run_tests() below.
"""

def examples():
    numbers = [4, 7, 2, 7, 9]
    print("List:", numbers)
    print("First element:", numbers[0])
    print("Length:", len(numbers))
    for index, value in enumerate(numbers):
        print(index, value)
    counts = {}
    for value in numbers:
        counts[value] = counts.get(value, 0) + 1
    print("Frequencies:", counts)


def find_max(nums: list[int]) -> int:
    """Return the largest value in a non-empty list without using max().

    Example: [4, 7, 2, 9] -> 9.
    Aim for O(n) time and O(1) auxiliary space.
    """
    raise NotImplementedError("Practice exercise: implement a single loop")


def contains_duplicate(nums: list[int]) -> bool:
    """Return whether any value occurs more than once.

    Examples: [1, 2, 1] -> True; [1, 2, 3] -> False.
    Hint: use a set. Aim for O(n) expected time.
    """
    raise NotImplementedError("Practice exercise: implement using a set")


def run_tests():
    assert find_max([4, 7, 2, 9]) == 9
    assert find_max([-8, -2, -10]) == -2
    assert find_max([5]) == 5
    assert contains_duplicate([1, 2, 1]) is True
    assert contains_duplicate([1, 2, 3]) is False
    assert contains_duplicate([]) is False
    print("All tests passed!")


if __name__ == "__main__":
    examples()
    # Uncomment after completing both exercises:
    # run_tests()
