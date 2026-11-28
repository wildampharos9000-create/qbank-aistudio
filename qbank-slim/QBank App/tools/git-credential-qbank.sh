#!/bin/sh
# Hands Git the GitHub token kept in QBank App\publish-token.txt, so saving to GitHub
# needs no sign-in window. The token is read when Git asks; it is never printed or uploaded.
[ "$1" = get ] || exit 0
d=$(dirname "$0")
[ -f "$d/../publish-token.txt" ] || exit 0
echo username=x-access-token
echo "password=$(tr -d '\r\n' < "$d/../publish-token.txt")"
