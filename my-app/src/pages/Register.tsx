import React, { useState } from "react";
import api from "../api";
import { useNavigate } from "react-router-dom";
import "../css/Register.css";

export default function Register() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    username: "",
    password: "",
    person: {
      firstName: "",
      lastName: "",
      email: "",
      phone: "",
      birthDay: "",
    },
  });

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target;

    if (name in form.person) {
      setForm({
        ...form,
        person: {
          ...form.person,
          [name]: value,
        },
      });
    } else {
      setForm({
        ...form,
        [name]: value,
      });
    }
  };

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!form.username || !form.password || !form.person.email) {
      alert("Please fill all required fields");
      return;
    }

    try {
      await api.post("/auth/register", form);
      alert("Created Successfully");
      navigate("/");
    } catch (error: any) {
      const message = error.response?.data?.message || "Register failed";
      alert(message);
    }
  };

  return (
    <div className="auth-container">
      <form className="auth-box" onSubmit={handleSubmit}>
        <h2>Register</h2>

        <input
          type="text"
          name="username"
          placeholder="Username..."
          value={form.username}
          onChange={handleChange}
        />

        <input
          type="password"
          name="password"
          placeholder="Password..."
          value={form.password}
          onChange={handleChange}
        />

        <input
          type="text"
          name="firstName"
          placeholder="First Name..."
          value={form.person.firstName}
          onChange={handleChange}
        />

        <input
          type="text"
          name="lastName"
          placeholder="Last Name..."
          value={form.person.lastName}
          onChange={handleChange}
        />

        <input
          type="email"
          name="email"
          placeholder="Email..."
          value={form.person.email}
          onChange={handleChange}
        />

        <input
          type="text"
          name="phone"
          placeholder="Phone..."
          value={form.person.phone}
          onChange={handleChange}
        />

        <input
          type="date"
          name="birthDay"
          placeholder="BirthDay..."
          value={form.person.birthDay}
          onChange={handleChange}
        />

        <button type="submit">Create Account</button>
        <button type="button" onClick={() => navigate("/")}>
          Already have an account
        </button>
      </form>
    </div>
  );
}
