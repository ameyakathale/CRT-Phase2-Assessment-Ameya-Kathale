// Q22 - Fixed React component
//
// Bug: useEffect had no dependency array [] — ran after every render,
//      setUsers triggered a re-render, which triggered useEffect again — infinite loop.
//
// Fix: add [] as second argument so it only runs once (on mount).
// Also added loading state that shows "Loading..." until data arrives.

import { useState, useEffect } from "react";

function UserList() {
    const [users, setUsers] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetch("/api/users")
            .then(res => res.json())
            .then(data => {
                setUsers(data);
                setLoading(false);
            });
    }, []); // <-- empty array = run only on first render, not on every re-render

    if (loading) {
        return <p>Loading...</p>;
    }

    return (
        <ul>
            {users.map(u => (
                <li key={u.id}>{u.name}</li>
            ))}
        </ul>
    );
}

export default UserList;
