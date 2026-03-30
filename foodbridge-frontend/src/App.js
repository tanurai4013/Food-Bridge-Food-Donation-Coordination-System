import React, { useEffect, useState } from "react";
import axios from "axios";

function App() {
  const [donations, setDonations] = useState([]);

  // Form state
  const [formData, setFormData] = useState({
    foodName: "",
    quantity: "",
    location: "",
    description: ""
  });

  const requestPickup = async (donationId) => {
  console.log("STEP 1: Clicked", donationId);

  try {
    console.log("STEP 2: Before API");

    const res = await axios.post("http://localhost:8080/pickup/request", {
      donationId: donationId,
      ngoId: 1
    });

    console.log("STEP 3: API Success", res.data);

    alert("Pickup requested successfully!");

    fetchDonations();

  } catch (error) {
    console.error("STEP 4: ERROR", error);
  }
};

  // Fetch donations
  useEffect(() => {
    fetchDonations();
  }, []);

  const fetchDonations = () => {
    axios.get("http://localhost:8080/donations")
      .then(res => setDonations(res.data))
      .catch(err => console.log(err));
  };

  // Handle input change
  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  // Submit form
  const handleSubmit = async (e) => {
    e.preventDefault();

    axios.post("http://localhost:8080/donations", {
      ...formData,
      quantity: parseInt(formData.quantity)
    })
    .then(() => {
      fetchDonations(); // refresh list
      setFormData({
        foodName: "",
        quantity: "",
        location: "",
        description: ""
      });
    })
    .catch(err => console.log(err));
  };

  const deleteDonation = async (id) => {

    if (!window.confirm("Are you sure?")) return;
    try {
      await axios.delete(`http://localhost:8080/donations/${id}`);
      fetchDonations();
    } catch (error) {
      console.error("Delete error:", error);
    }
  };

  return (
    <div style={{ textAlign: "center", marginBottom: "20px" }}>
      <h1 style={{ textAlign: "center" }}>
  FoodBridge 🍱
</h1>

      {/* FORM */}
      <form onSubmit={handleSubmit} style={{ marginBottom: "20px" }}>
        <input
          name="foodName"
          placeholder="Food Name"
          value={formData.foodName}
          onChange={handleChange}
        />
        <br />

        <input
          name="quantity"
          placeholder="Quantity"
          value={formData.quantity}
          onChange={handleChange}
        />
        <br />

        <input
          name="location"
          placeholder="Location"
          value={formData.location}
          onChange={handleChange}
        />
        <br />

        <input
          name="description"
          placeholder="Description"
          value={formData.description}
          onChange={handleChange}
        />
        <br />

        <button type="submit">Add Donation</button>
      </form>

      {/* LIST */}
      {donations.map(d => (

  <div
  key={d.id} className="card"
  style={{
    border: "1px solid #ddd",
    borderRadius: "10px",
    padding: "15px",
    margin: "15px",
    boxShadow: "0 2px 5px rgba(0,0,0,0.1)"
  }}
>

    <h3>{d.foodName}</h3>
<p><b>Quantity:</b> {d.quantity}</p>
<p><b>Location:</b> {d.location}</p>
<p><b>Description:</b> {d.description}</p>
    <p style={{
  color:
    d.status === "AVAILABLE"
      ? "green"
      : d.status === "REQUESTED"
      ? "orange"
      : "gray"
}}>
  Status: {d.status}
</p>

   <button
  disabled={d.status !== "AVAILABLE"}
  onClick={() => requestPickup(d.id)}
  style={{
    padding: "8px 12px",
    borderRadius: "5px",
    border: "none",
    backgroundColor: d.status === "AVAILABLE" ? "#28a745" : "#ccc",
    color: "white",
    cursor: d.status === "AVAILABLE" ? "pointer" : "not-allowed"
  }}
>
  {d.status === "AVAILABLE" ? "Request Pickup" : "Requested"}
</button>

<button
  disabled={d.status === "ACCEPTED"}
  onClick={() => deleteDonation(d.id)}
>
  Delete
</button>


  </div>
))}
    </div>
  );
}

export default App;