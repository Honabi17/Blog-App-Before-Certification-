import { BrowserRouter, Routes, Route } from "react-router-dom";
import "./App.css";
import Login from "./pages/Login";
import Register from "./pages/Register";
import ProtectedRoute from "./components/route/ProtectedRoute";
import Dashboard from "./pages/Dashboard";
import CreatePost from "./pages/posts/CreatePost";
import ManagePost from "./pages/posts/ManagePost";
import EditPost from "./pages/posts/EditPost";
import ViewPost from "./pages/posts/ViewPost";
import CreateCategory from "./pages/categories/CreateCategory";
import ManageCategories from "./pages/categories/ManageCategories";
import ManageComments from "./pages/comments/ManageComments";
import LatestComments from "./pages/comments/LatestComments";
import StatsPosts from "./pages/stats/StatsPosts";
import StatsActivity from "./pages/stats/StatsActivity";
import EditCategory from "./pages/categories/EditCategory";
import PermissionsCategory from "./pages/categories/PermissionsCategory";
import AppLayout from "./components/layout/AppLayout";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Login />} />
        <Route path="/register" element={<Register />} />

        <Route
          element={
            <ProtectedRoute>
              <AppLayout />
            </ProtectedRoute>
          }
        >
          <Route path="/dashboard" element={<Dashboard />} />

          <Route path="/posts/new" element={<CreatePost />} />
          <Route path="/posts" element={<ManagePost />} />
          <Route path="/posts/:id" element={<ViewPost />} />
          <Route path="/posts/edit/:id" element={<EditPost />} />

          <Route path="/categories/new" element={<CreateCategory />} />
          <Route path="/categories" element={<ManageCategories />} />
          <Route path="/categories/edit/:id" element={<EditCategory />} />
          <Route
            path="/categories/:id/permissions"
            element={<PermissionsCategory />}
          />

          <Route path="/comments/moderate" element={<ManageComments />} />
          <Route path="/comments" element={<LatestComments />} />

          <Route path="/stats/posts" element={<StatsPosts />} />
          <Route path="/stats/activity" element={<StatsActivity />} />
        </Route>
      </Routes>
    </BrowserRouter>
  );
}

export default App;
