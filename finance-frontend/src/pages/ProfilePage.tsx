import React, { useState, useEffect } from 'react';
import Sidebar from '../components/Sidebar';
import { useAuthStore } from '../store/authStore';
import apiClient from '../api/axios';
import { User, Role } from '../types';
import toast from 'react-hot-toast';

const ProfilePage = () => {
  const user = useAuthStore((state) => state.user);

  if (!user) {
    return <div>Loading...</div>;
  }

  const getRoleColor = (role: Role) => {
    switch (role) {
      case Role.ADMIN:
        return 'badge-admin';
      case Role.ANALYST:
        return 'badge-analyst';
      case Role.VIEWER:
        return 'badge-viewer';
      default:
        return '';
    }
  };

  return (
    <div className="flex">
      <Sidebar />
      <div className="flex-1 lg:ml-0 mt-16 lg:mt-0 p-6">
        <div className="max-w-2xl mx-auto">
          <h1 className="text-3xl font-bold mb-8">Profile</h1>

          <div className="card">
            <div className="flex items-center gap-6 mb-8">
              <div className="w-24 h-24 bg-blue-500 rounded-full flex items-center justify-center text-white text-4xl">
                {user.name.charAt(0).toUpperCase()}
              </div>
              <div>
                <h2 className="text-2xl font-bold">{user.name}</h2>
                <p className="text-gray-600">{user.email}</p>
              </div>
            </div>

            <div className="space-y-4 border-t pt-6">
              <div>
                <label className="text-sm text-gray-600">Name</label>
                <p className="text-lg font-semibold">{user.name}</p>
              </div>

              <div>
                <label className="text-sm text-gray-600">Email</label>
                <p className="text-lg font-semibold">{user.email}</p>
              </div>

              <div>
                <label className="text-sm text-gray-600">Role</label>
                <p className="text-lg">
                  <span className={`badge ${getRoleColor(user.role as Role)}`}>
                    {user.role}
                  </span>
                </p>
              </div>

              <div>
                <label className="text-sm text-gray-600">Status</label>
                <p className="text-lg">
                  <span className={`badge badge-${user.status.toLowerCase()}`}>
                    {user.status}
                  </span>
                </p>
              </div>

              <div>
                <label className="text-sm text-gray-600">Member Since</label>
                <p className="text-lg font-semibold">
                  {new Date(user.createdAt).toLocaleDateString()}
                </p>
              </div>

              <div>
                <label className="text-sm text-gray-600">Last Updated</label>
                <p className="text-lg font-semibold">
                  {new Date(user.updatedAt).toLocaleDateString()}
                </p>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default ProfilePage;
